package co.com.zabdi.dynamodb;

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbAttribute;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;

import java.math.BigDecimal;

@DynamoDbBean
public class ReportEntity {

    private String id;
    private int totalSolicitudesAprobadas;
    private BigDecimal montoTotalAprobado;

    public ReportEntity() {
    }

    public ReportEntity(String id, int totalSolicitudesAprobadas, BigDecimal montoTotalAprobado) {
        this.id = id;
        this.totalSolicitudesAprobadas = totalSolicitudesAprobadas;
        this.montoTotalAprobado = montoTotalAprobado;
    }

    @DynamoDbPartitionKey
    @DynamoDbAttribute("id")
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }


    @DynamoDbAttribute("totalSolicitudesAprobadas")
    public int getTotalSolicitudesAprobadas() {
        return totalSolicitudesAprobadas;
    }

    public void setTotalSolicitudesAprobadas(int totalSolicitudesAprobadas) {
        this.totalSolicitudesAprobadas = totalSolicitudesAprobadas;
    }

    @DynamoDbAttribute("montoTotalAprobado")
    public BigDecimal getMontoTotalAprobado() {
        return montoTotalAprobado;
    }

    public void setMontoTotalAprobado(BigDecimal montoTotalAprobado) {
        this.montoTotalAprobado = montoTotalAprobado;
    }
}