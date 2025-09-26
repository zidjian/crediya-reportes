package co.com.zabdi;

import co.com.zabdi.model.Report;
import co.com.zabdi.model.ReportMessage;
import co.com.zabdi.usecase.GetReportsUseCase;
import co.com.zabdi.usecase.ProcessReportUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/reportes")
@RequiredArgsConstructor
public class ReportController {

    private final GetReportsUseCase getReportsUseCase;
    private final ProcessReportUseCase processReportUseCase;

    @GetMapping
    public Flux<Report> getReports() {
        return getReportsUseCase.getAllReports();
    }

    @PostMapping
    public Mono<ResponseEntity<Void>> createReport(@RequestBody ReportMessage reportMessage) {
        return processReportUseCase.processReport(reportMessage)
                .map(v -> ResponseEntity.status(HttpStatus.CREATED).<Void>build())
                .onErrorReturn(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build());
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<Void>> updateReport(@PathVariable String id, @RequestBody ReportMessage reportMessage) {
        return processReportUseCase.processReport(reportMessage)
                .map(v -> ResponseEntity.ok().<Void>build())
                .onErrorReturn(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build());
    }
}