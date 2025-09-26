package co.com.zabdi.usecase;

import co.com.zabdi.model.gateways.EmailGateway;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class SendEmailUseCase {

    private final EmailGateway emailGateway;

    public Mono<Void> sendEmail(String to, String subject, String body) {
        if (to == null || to.trim().isEmpty()) {
            return Mono.error(new IllegalArgumentException("Email 'to' cannot be null or empty"));
        }
        return emailGateway.sendEmail(to, subject, body);
    }
}