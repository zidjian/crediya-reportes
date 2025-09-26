package co.com.zabdi.dynamodb.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.ProfileCredentialsProvider;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.auth.credentials.WebIdentityTokenFileCredentialsProvider;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.metrics.MetricPublisher;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.dynamodb.DynamoDbAsyncClient;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.AttributeDefinition;
import software.amazon.awssdk.services.dynamodb.model.CreateTableRequest;
import software.amazon.awssdk.services.dynamodb.model.DescribeTableRequest;
import software.amazon.awssdk.services.dynamodb.model.KeySchemaElement;
import software.amazon.awssdk.services.dynamodb.model.KeyType;
import software.amazon.awssdk.services.dynamodb.model.ResourceNotFoundException;
import software.amazon.awssdk.services.dynamodb.model.ScalarAttributeType;

import java.net.URI;

@Configuration
public class DynamoDBConfig {

    @Bean
    @Profile({"local", "default"})
    public DynamoDbAsyncClient amazonDynamoDBAsync(@Value("${aws.dynamodb.endpoint}") String endpoint,
                                              @Value("${aws.region}") String region,
                                              MetricPublisher publisher) {
        AwsBasicCredentials awsCredentials = AwsBasicCredentials.create("local", "local");
        return DynamoDbAsyncClient.builder()
                .credentialsProvider(StaticCredentialsProvider.create(awsCredentials))
                .region(Region.of(region))
                .endpointOverride(URI.create(endpoint))
                .overrideConfiguration(o -> o.addMetricPublisher(publisher))
                .build();
    }

    @Bean
    @Profile({"local", "default"})
    public DynamoDbClient amazonDynamoDBSync(@Value("${aws.dynamodb.endpoint}") String endpoint,
                                             @Value("${aws.region}") String region,
                                             MetricPublisher publisher) {
        AwsBasicCredentials awsCredentials = AwsBasicCredentials.create("local", "local");
        return DynamoDbClient.builder()
                .credentialsProvider(StaticCredentialsProvider.create(awsCredentials))
                .region(Region.of(region))
                .endpointOverride(URI.create(endpoint))
                .overrideConfiguration(o -> o.addMetricPublisher(publisher))
                .build();
    }

    @Bean("amazonDynamoDBAsync")
    @Profile({"dev", "cer", "pdn"})
    public DynamoDbAsyncClient amazonDynamoDBAsyncDev(MetricPublisher publisher, @Value("${aws.region}") String region) {
        return DynamoDbAsyncClient.builder()
                .credentialsProvider(WebIdentityTokenFileCredentialsProvider.create())
                .region(Region.of(region))
                .overrideConfiguration(o -> o.addMetricPublisher(publisher))
                .build();
    }

    @Bean("amazonDynamoDBSync")
    @Profile({"dev", "cer", "pdn"})
    public DynamoDbClient amazonDynamoDBSyncDev(MetricPublisher publisher, @Value("${aws.region}") String region) {
        return DynamoDbClient.builder()
                .credentialsProvider(WebIdentityTokenFileCredentialsProvider.create())
                .region(Region.of(region))
                .overrideConfiguration(o -> o.addMetricPublisher(publisher))
                .build();
    }

    @Bean
    public DynamoDbEnhancedAsyncClient getDynamoDbEnhancedAsyncClient(@Qualifier("amazonDynamoDBAsync") DynamoDbAsyncClient client) {
        return DynamoDbEnhancedAsyncClient.builder()
                .dynamoDbClient(client)
                .build();
    }

    @Bean
    public TableInitializer tableInitializer(@Qualifier("amazonDynamoDBAsync") DynamoDbAsyncClient dynamoDbClient) {
        return new TableInitializer(dynamoDbClient);
    }

    public static class TableInitializer {

        private final DynamoDbAsyncClient dynamoDbClient;

        public TableInitializer(DynamoDbAsyncClient dynamoDbClient) {
            this.dynamoDbClient = dynamoDbClient;
            initializeTable();
        }

        private void initializeTable() {
            String tableName = "reportes_db";
            try {
                dynamoDbClient.describeTable(DescribeTableRequest.builder().tableName(tableName).build()).join();
            } catch (Exception e) {
                if (e.getCause() instanceof ResourceNotFoundException) {
                    CreateTableRequest createTableRequest = CreateTableRequest.builder()
                            .tableName(tableName)
                            .keySchema(KeySchemaElement.builder()
                                    .attributeName("id")
                                    .keyType(KeyType.HASH)
                                    .build())
                            .attributeDefinitions(AttributeDefinition.builder()
                                    .attributeName("id")
                                    .attributeType(ScalarAttributeType.S)
                                    .build())
                            .billingMode("PAY_PER_REQUEST")
                            .build();
                    try {
                        dynamoDbClient.createTable(createTableRequest).join();
                    } catch (Exception ex) {
                        // Log or handle
                    }
                }
            }
        }
    }

}
