package co.com.zabdi.sqs.listener;

import co.com.zabdi.model.ReportMessage;
import co.com.zabdi.usecase.ProcessReportUseCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.services.sqs.model.Message;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.Function;

@Service
@RequiredArgsConstructor
@Slf4j
public class SQSProcessor implements Function<Message, Mono<Void>> {
    
    private final ProcessReportUseCase processReportUseCase;
    private final ObjectMapper objectMapper;

    @Override
    public Mono<Void> apply(Message message) {
        return parseMessage(message.body())
                .flatMap(processReportUseCase::processReport)
                .doOnSuccess(result -> log.info("Mensaje SQS procesado exitosamente: {}", message.body()))
                .doOnError(error -> log.error("Error al procesar el mensaje SQS: {}", message.body(), error))
                .onErrorResume(error -> {
                    log.warn("Reanudando desde error para el mensaje: {}", message.body());
                    return Mono.empty();
                });
    }

    private Mono<ReportMessage> parseMessage(String messageBody) {
        return Mono.fromCallable(() -> {
            log.info("Procesando mensaje SQS: {}", messageBody);
            
            // Parse the JSON message
            var jsonNode = objectMapper.readTree(messageBody);
            
            // Parse the date string to LocalDateTime
            String fechaHoraStr = jsonNode.get("fechaHora").asText();
            LocalDateTime fechaHora = LocalDateTime.parse(fechaHoraStr,
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            
            return ReportMessage.builder()
                    .accion(jsonNode.get("accion").asText())
                    .fechaHora(fechaHora)
                    .totalSolicitudesAprobadas(jsonNode.get("totalSolicitudesAprobadas").asInt())
                    .montoTotalAprobado(jsonNode.get("montoTotalAprobado").decimalValue())
                    .build();
        });
    }
}
