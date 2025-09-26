package co.com.zabdi.usecase;

import co.com.zabdi.model.gateways.EmailGateway;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SendEmailUseCaseTest {

    @Mock
    private EmailGateway emailGateway;

    @InjectMocks
    private SendEmailUseCase sendEmailUseCase;

    @Test
    void pruebaEnviarEmailExitoso() {
        // Arrange
        String to = "test@example.com";
        String subject = "Test Subject";
        String body = "Test Body";
        when(emailGateway.sendEmail(to, subject, body)).thenReturn(Mono.empty());

        // Act
        Mono<Void> result = sendEmailUseCase.sendEmail(to, subject, body);

        // Assert
        StepVerifier.create(result)
            .verifyComplete();
        verify(emailGateway).sendEmail(to, subject, body);
    }

    @Test
    void pruebaEnviarEmailConToNulo() {
        // Arrange
        String to = null;
        String subject = "Subject";
        String body = "Body";

        // Act
        Mono<Void> result = sendEmailUseCase.sendEmail(to, subject, body);

        // Assert
        StepVerifier.create(result)
            .expectError(IllegalArgumentException.class)
            .verify();
        verify(emailGateway, never()).sendEmail(any(), any(), any());
    }

    @Test
    void pruebaEnviarEmailConToVacio() {
        // Arrange
        String to = "";
        String subject = "Subject";
        String body = "Body";

        // Act
        Mono<Void> result = sendEmailUseCase.sendEmail(to, subject, body);

        // Assert
        StepVerifier.create(result)
            .expectError(IllegalArgumentException.class)
            .verify();
        verify(emailGateway, never()).sendEmail(any(), any(), any());
    }

    @Test
    void pruebaEnviarEmailConToConEspaciosEnBlanco() {
        // Arrange
        String to = "   ";
        String subject = "Subject";
        String body = "Body";

        // Act
        Mono<Void> result = sendEmailUseCase.sendEmail(to, subject, body);

        // Assert
        StepVerifier.create(result)
            .expectError(IllegalArgumentException.class)
            .verify();
        verify(emailGateway, never()).sendEmail(any(), any(), any());
    }

    @Test
    void pruebaEnviarEmailConErrorEnGateway() {
        // Arrange
        String to = "test@example.com";
        String subject = "Subject";
        String body = "Body";
        RuntimeException exception = new RuntimeException("Gateway error");
        when(emailGateway.sendEmail(to, subject, body)).thenReturn(Mono.error(exception));

        // Act
        Mono<Void> result = sendEmailUseCase.sendEmail(to, subject, body);

        // Assert
        StepVerifier.create(result)
            .expectError(RuntimeException.class)
            .verify();
        verify(emailGateway).sendEmail(to, subject, body);
    }
}