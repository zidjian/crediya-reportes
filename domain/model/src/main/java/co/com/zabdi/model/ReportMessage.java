package co.com.zabdi.model;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Value
@Builder(toBuilder = true)
public class ReportMessage {
    String accion;
    LocalDateTime fechaHora;
    Integer totalSolicitudesAprobadas;
    BigDecimal montoTotalAprobado;
}