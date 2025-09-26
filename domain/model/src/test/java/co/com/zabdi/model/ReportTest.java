package co.com.zabdi.model;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class ReportTest {

    @Test
    void pruebaCreacionDeReporteYGettersSetters() {
        // Arrange
        Report report = new Report();
        String id = "test-id";
        int totalSolicitudes = 10;
        BigDecimal monto = BigDecimal.valueOf(100.50);

        // Act
        report.setId(id);
        report.setTotalSolicitudesAprobadas(totalSolicitudes);
        report.setMontoTotalAprobado(monto);

        // Assert
        assertEquals(id, report.getId());
        assertEquals(totalSolicitudes, report.getTotalSolicitudesAprobadas());
        assertEquals(monto, report.getMontoTotalAprobado());
    }

    @Test
    void pruebaIgualdadYHashCodeDeReporte() {
        // Arrange
        Report report1 = new Report();
        report1.setId("id1");
        report1.setTotalSolicitudesAprobadas(5);
        report1.setMontoTotalAprobado(BigDecimal.ONE);

        Report report2 = new Report();
        report2.setId("id1");
        report2.setTotalSolicitudesAprobadas(5);
        report2.setMontoTotalAprobado(BigDecimal.ONE);

        Report report3 = new Report();
        report3.setId("id2");

        // Act & Assert
        assertEquals(report1, report2);
        assertEquals(report1.hashCode(), report2.hashCode());
        assertNotEquals(report1, report3);
        assertNotEquals(report1.hashCode(), report3.hashCode());
    }

    @Test
    void pruebaToStringDeReporte() {
        // Arrange
        Report report = new Report();
        report.setId("id");
        report.setTotalSolicitudesAprobadas(1);
        report.setMontoTotalAprobado(BigDecimal.ZERO);

        // Act
        String toString = report.toString();

        // Assert
        assertNotNull(toString);
        assertTrue(toString.contains("id"));
        assertTrue(toString.contains("1"));
        assertTrue(toString.contains("0"));
    }

    @Test
    void pruebaValoresPorDefectoDeReporte() {
        // Arrange & Act
        Report report = new Report();

        // Assert
        assertNull(report.getId());
        assertEquals(0, report.getTotalSolicitudesAprobadas());
        assertNull(report.getMontoTotalAprobado());
    }
}