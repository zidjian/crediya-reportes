package co.com.zabdi.config;

import co.com.zabdi.model.gateways.EmailGateway;
import co.com.zabdi.model.gateways.ReportRepository;
import co.com.zabdi.usecase.GetReportsUseCase;
import co.com.zabdi.usecase.ProcessReportUseCase;
import co.com.zabdi.usecase.SendEmailUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCasesConfig {

    @Bean
    public GetReportsUseCase getReportsUseCase(ReportRepository reportRepository) {
        return new GetReportsUseCase(reportRepository);
    }

    @Bean
    public ProcessReportUseCase processReportUseCase(ReportRepository reportRepository) {
        return new ProcessReportUseCase(reportRepository);
    }

    @Bean
    public SendEmailUseCase sendEmailUseCase(EmailGateway emailGateway) {
        return new SendEmailUseCase(emailGateway);
    }
}