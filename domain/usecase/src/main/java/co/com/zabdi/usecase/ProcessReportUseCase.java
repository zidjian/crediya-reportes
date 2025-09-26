package co.com.zabdi.usecase;

import co.com.zabdi.model.Report;
import co.com.zabdi.model.ReportMessage;
import co.com.zabdi.model.gateways.ReportRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class ProcessReportUseCase {

    private final ReportRepository reportRepository;

    public Mono<Void> processReport(ReportMessage reportMessage) {
        if (reportMessage == null) {
            return Mono.error(new IllegalArgumentException("ReportMessage cannot be null"));
        }
        return Mono.fromRunnable(() -> {
            System.out.println("Mensaje recibido: " + reportMessage);
        }).then(saveReport(reportMessage));
    }

    private Mono<Void> saveReport(ReportMessage reportMessage) {
        return Mono.fromCallable(() -> {
            String id = "main-report";
            Report report = new Report();
            report.setId(id);
            report.setTotalSolicitudesAprobadas(reportMessage.getTotalSolicitudesAprobadas());
            report.setMontoTotalAprobado(reportMessage.getMontoTotalAprobado());
            return report;
        }).flatMap(reportRepository::save);
    }
}