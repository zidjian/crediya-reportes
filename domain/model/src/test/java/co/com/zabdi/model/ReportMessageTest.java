package co.com.zabdi.model;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class ReportMessageTest {

    @Test
    void pruebaConstructorBuilderYGettersDeMensajeDeReporte() {
        // Arrange
        String accion = "procesar";
        LocalDateTime fechaHora = LocalDateTime.of(2023, 1, 1, 12, 0);
        Integer totalSolicitudes = 15;
        BigDecimal monto = BigDecimal.valueOf(200.75);

        // Act
        ReportMessage message = ReportMessage.builder()
            .accion(accion)
            .fechaHora(fechaHora)
            .totalSolicitudesAprobadas(totalSolicitudes)
            .montoTotalAprobado(monto)
            .build();

        // Assert
        assertEquals(accion, message.getAccion());
        assertEquals(fechaHora, message.getFechaHora());
        assertEquals(totalSolicitudes, message.getTotalSolicitudesAprobadas());
        assertEquals(monto, message.getMontoTotalAprobado());
    }

    @Test
    void pruebaIgualdadYHashCodeDeMensajeDeReporte() {
        // Arrange
        ReportMessage msg1 = ReportMessage.builder()
            .accion("a")
            .fechaHora(LocalDateTime.now())
            .totalSolicitudesAprobadas(1)
            .montoTotalAprobado(BigDecimal.ONE)
            .build();

        ReportMessage msg2 = ReportMessage.builder()
            .accion("a")
            .fechaHora(msg1.getFechaHora())
            .totalSolicitudesAprobadas(1)
            .montoTotalAprobado(BigDecimal.ONE)
            .build();

        ReportMessage msg3 = ReportMessage.builder()
            .accion("b")
            .build();

        // Act & Assert
        assertEquals(msg1, msg2);
        assertEquals(msg1.hashCode(), msg2.hashCode());
        assertNotEquals(msg1, msg3);
        assertNotEquals(msg1.hashCode(), msg3.hashCode());
    }

    @Test
    void pruebaToStringDeMensajeDeReporte() {
        // Arrange
        ReportMessage message = ReportMessage.builder()
            .accion("test")
            .fechaHora(LocalDateTime.of(2023, 1, 1, 0, 0))
            .totalSolicitudesAprobadas(0)
            .montoTotalAprobado(BigDecimal.ZERO)
            .build();

        // Act
        String toString = message.toString();

        // Assert
        assertNotNull(toString);
        assertTrue(toString.contains("test"));
        assertTrue(toString.contains("2023"));
    }

    @Test
    void pruebaConstructorBuilderConNulosDeMensajeDeReporte() {
        // Arrange & Act
        ReportMessage message = ReportMessage.builder().build();

        // Assert
        assertNull(message.getAccion());
        assertNull(message.getFechaHora());
        assertNull(message.getTotalSolicitudesAprobadas());
        assertNull(message.getMontoTotalAprobado());
    }
}