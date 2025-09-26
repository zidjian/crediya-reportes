package co.com.zabdi.config;

import co.com.zabdi.model.gateways.EmailGateway;
import co.com.zabdi.sesemail.SESEmailAdapter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.services.ses.SesClient;

@Configuration
public class SESConfig {

    @Bean
    public SesClient sesClient() {
        return SesClient.builder().build();
    }

    @Bean
    public EmailGateway emailGateway(SesClient sesClient, @Value("${email.from}") String fromEmail) {
        return new SESEmailAdapter(sesClient, fromEmail);
    }
}