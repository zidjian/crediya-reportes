package co.com.zabdi.dynamodb;

import co.com.zabdi.model.Report;
import co.com.zabdi.model.gateways.ReportRepository;
import lombok.extern.log4j.Log4j2;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbAsyncTable;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.services.dynamodb.model.ResourceNotFoundException;

@Repository
@Log4j2
public class ReportDynamoDBRepository implements ReportRepository {

    private final DynamoDbAsyncTable<ReportEntity> table;
    private final ObjectMapper mapper;

    public ReportDynamoDBRepository(DynamoDbEnhancedAsyncClient connectionFactory, ObjectMapper mapper) {
        this.mapper = mapper;
        this.table = connectionFactory.table("reportes_db", TableSchema.fromBean(ReportEntity.class));
    }

    @Override
    public Mono<Void> save(Report report) {
        ReportEntity entity = mapper.map(report, ReportEntity.class);
        entity.setId(report.getId()); // Ensure id is set for DynamoDB key
        return Mono.fromFuture(table.putItem(entity))
                .doOnError(ResourceNotFoundException.class, e -> log.error("Tabla 'reports' no encontrada", e))
                .then();
    }

    @Override
    public Flux<Report> findAll() {
        return Flux.from(table.scan().map(page -> page.items().stream().map(this::toModel).toList()).flatMapIterable(list -> list));
    }

    private Report toModel(ReportEntity entity) {
        return mapper.map(entity, Report.class);
    }
}