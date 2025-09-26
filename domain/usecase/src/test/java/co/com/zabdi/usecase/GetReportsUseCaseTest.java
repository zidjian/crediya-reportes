package co.com.zabdi.usecase;

import co.com.zabdi.model.Report;
import co.com.zabdi.model.gateways.ReportRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GetReportsUseCaseTest {

    @Mock
    private ReportRepository reportRepository;

    @InjectMocks
    private GetReportsUseCase getReportsUseCase;

    @Test
    void pruebaObtenerTodosLosReportesDevuelveFluxDeReportes() {
        // Arrange
        Report report1 = new Report();
        report1.setId("1");
        Report report2 = new Report();
        report2.setId("2");
        Flux<Report> expectedFlux = Flux.just(report1, report2);
        when(reportRepository.findAll()).thenReturn(expectedFlux);

        // Act
        Flux<Report> result = getReportsUseCase.getAllReports();

        // Assert
        StepVerifier.create(result)
            .expectNext(report1)
            .expectNext(report2)
            .verifyComplete();
        verify(reportRepository).findAll();
    }

    @Test
    void pruebaObtenerTodosLosReportesDevuelveFluxVacio() {
        // Arrange
        Flux<Report> emptyFlux = Flux.empty();
        when(reportRepository.findAll()).thenReturn(emptyFlux);

        // Act
        Flux<Report> result = getReportsUseCase.getAllReports();

        // Assert
        StepVerifier.create(result)
            .verifyComplete();
        verify(reportRepository).findAll();
    }

    @Test
    void pruebaObtenerTodosLosReportesManejaError() {
        // Arrange
        RuntimeException exception = new RuntimeException("Repository error");
        when(reportRepository.findAll()).thenReturn(Flux.error(exception));

        // Act
        Flux<Report> result = getReportsUseCase.getAllReports();

        // Assert
        StepVerifier.create(result)
            .expectError(RuntimeException.class)
            .verify();
        verify(reportRepository).findAll();
    }
}