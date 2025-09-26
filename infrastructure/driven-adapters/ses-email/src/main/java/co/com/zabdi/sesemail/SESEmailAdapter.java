package co.com.zabdi.sesemail;

import co.com.zabdi.model.gateways.EmailGateway;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.services.ses.SesClient;
import software.amazon.awssdk.services.ses.model.*;

@RequiredArgsConstructor
public class SESEmailAdapter implements EmailGateway {

    private final SesClient sesClient;
    private final String fromEmail;

    @Override
    public Mono<Void> sendEmail(String to, String subject, String body) {
        return Mono.fromCallable(() -> {
            SendEmailRequest request = SendEmailRequest.builder()
                    .source(fromEmail)
                    .destination(Destination.builder().toAddresses(to).build())
                    .message(Message.builder()
                            .subject(Content.builder().data(subject).build())
                            .body(Body.builder().text(Content.builder().data(body).build()).build())
                            .build())
                    .build();

            sesClient.sendEmail(request);
            return null;
        });
    }
}