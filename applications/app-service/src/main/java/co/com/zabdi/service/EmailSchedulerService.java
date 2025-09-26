package co.com.zabdi.service;

import co.com.zabdi.model.Report;
import co.com.zabdi.usecase.GetReportsUseCase;
import co.com.zabdi.usecase.SendEmailUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailSchedulerService {

    private final SendEmailUseCase sendEmailUseCase;
    private final GetReportsUseCase getReportsUseCase;

    @Value("${email.recipient}")
    private String recipientEmail;

    @Scheduled(cron = "0 0/1 * * * ?")
    public void sendDailyReportEmail() {
        log.info("Sending daily report email to {}", recipientEmail);
        getReportsUseCase.getAllReports()
                .next() // Take the first report, assuming there's one main report
                .flatMap(this::formatAndSendEmail)
                .doOnSuccess(unused -> log.info("Email sent successfully"))
                .doOnError(error -> log.error("Failed to send email", error))
                .subscribe();
    }

    private Mono<Void> formatAndSendEmail(Report report) {
        String subject = "Reporte Diario";
        String body = String.format(
                "Reporte diario:\n\n" +
                "Total solicitudes aprobadas: %d\n" +
                "Monto total aprobado: %.2f",
                report.getTotalSolicitudesAprobadas(),
                report.getMontoTotalAprobado()
        );
        return sendEmailUseCase.sendEmail(recipientEmail, subject, body);
    }
}