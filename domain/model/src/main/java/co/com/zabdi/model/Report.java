package co.com.zabdi.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class Report {
    private String id;
    private int totalSolicitudesAprobadas;
    private BigDecimal montoTotalAprobado;
}