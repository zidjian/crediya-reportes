package co.com.zabdi.model.gateways;

import co.com.zabdi.model.Report;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ReportRepository {

    Mono<Void> save(Report report);

    Flux<Report> findAll();

}