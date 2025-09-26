package co.com.zabdi.usecase;

import co.com.zabdi.model.Report;
import co.com.zabdi.model.ReportMessage;
import co.com.zabdi.model.gateways.ReportRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatcher;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProcessReportUseCaseTest {

    @Mock
    private ReportRepository reportRepository;

    @InjectMocks
    private ProcessReportUseCase processReportUseCase;

    @Test
    void pruebaProcesarReporteExitoso() {
        // Arrange
        ReportMessage reportMessage = ReportMessage.builder()
            .accion("procesar")
            .fechaHora(LocalDateTime.now())
            .totalSolicitudesAprobadas(10)
            .montoTotalAprobado(BigDecimal.valueOf(500.00))
            .build();
        when(reportRepository.save(any(Report.class))).thenReturn(Mono.empty());

        // Act
        Mono<Void> result = processReportUseCase.processReport(reportMessage);

        // Assert
        StepVerifier.create(result)
            .verifyComplete();
        verify(reportRepository).save(argThat(report ->
            "main-report".equals(report.getId()) &&
            report.getTotalSolicitudesAprobadas() == 10 &&
            BigDecimal.valueOf(500.00).equals(report.getMontoTotalAprobado())
        ));
    }

    @Test
    void pruebaProcesarReporteConTotalSolicitudesNulo() {
        // Arrange
        ReportMessage reportMessage = ReportMessage.builder()
            .totalSolicitudesAprobadas(null)
            .montoTotalAprobado(BigDecimal.TEN)
            .build();

        // Act
        Mono<Void> result = processReportUseCase.processReport(reportMessage);

        // Assert
        StepVerifier.create(result)
            .expectError(NullPointerException.class)
            .verify();
        verify(reportRepository, never()).save(any());
    }

    @Test
    void pruebaProcesarReporteConMensajeNulo() {
        // Arrange
        ReportMessage reportMessage = null;

        // Act
        Mono<Void> result = processReportUseCase.processReport(reportMessage);

        // Assert
        StepVerifier.create(result)
            .expectError(IllegalArgumentException.class)
            .verify();
        verify(reportRepository, never()).save(any());
    }

    @Test
    void pruebaProcesarReporteConErrorEnRepositorio() {
        // Arrange
        ReportMessage reportMessage = ReportMessage.builder()
            .totalSolicitudesAprobadas(5)
            .montoTotalAprobado(BigDecimal.TEN)
            .build();
        RuntimeException exception = new RuntimeException("Save error");
        when(reportRepository.save(any(Report.class))).thenReturn(Mono.error(exception));

        // Act
        Mono<Void> result = processReportUseCase.processReport(reportMessage);

        // Assert
        StepVerifier.create(result)
            .expectError(RuntimeException.class)
            .verify();
        verify(reportRepository).save(any(Report.class));
    }
}