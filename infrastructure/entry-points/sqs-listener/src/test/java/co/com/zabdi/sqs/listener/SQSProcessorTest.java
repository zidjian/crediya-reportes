package co.com.zabdi.sqs.listener;

import co.com.zabdi.usecase.ProcessReportUseCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import software.amazon.awssdk.services.sqs.model.Message;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SQSProcessorTest {

    @Mock
    private ProcessReportUseCase processReportUseCase;
    
    private ObjectMapper objectMapper;
    private SQSProcessor sqsProcessor;

    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        sqsProcessor = new SQSProcessor(processReportUseCase, objectMapper);
    }

    @Test
    void shouldProcessValidReportMessage() {
        // Given
        String messageBody = """
            {
                "accion": "actualizarSolicitud",
                "fechaHora": "2025-09-25 18:12:30",
                "totalSolicitudesAprobadas": 15,
                "montoTotalAprobado": 250000.50
            }
            """;
        
        Message message = Message.builder()
                .body(messageBody)
                .build();

        when(processReportUseCase.processReport(any())).thenReturn(Mono.empty());

        // When & Then
        StepVerifier.create(sqsProcessor.apply(message))
                .verifyComplete();
    }

    @Test
    void shouldHandleInvalidMessageGracefully() {
        // Given
        String invalidMessageBody = "invalid json";
        
        Message message = Message.builder()
                .body(invalidMessageBody)
                .build();

        // When & Then
        StepVerifier.create(sqsProcessor.apply(message))
                .verifyComplete();
    }
}