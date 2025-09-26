package co.com.zabdi.usecase;

import co.com.zabdi.model.Report;
import co.com.zabdi.model.gateways.ReportRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;

@RequiredArgsConstructor
public class GetReportsUseCase {

    private final ReportRepository reportRepository;

    public Flux<Report> getAllReports() {
        return reportRepository.findAll();
    }
}