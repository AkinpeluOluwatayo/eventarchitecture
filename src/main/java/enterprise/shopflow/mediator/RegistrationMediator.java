package enterprise.shopflow.mediator;

import enterprise.shopflow.events.processing.CreateAccountEvent;
import enterprise.shopflow.events.processing.SendEmailEvent;
import enterprise.shopflow.events.processing.ValidateUserEvent;
import enterprise.shopflow.events.registration.UserRegistrationEvent;
import enterprise.shopflow.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RegistrationMediator {

    private final ApplicationEventPublisher publish;

    @EventListener
    public void handleRegistration(UserRegistrationEvent event) {

        User user = event.getUser();
        publish.publishEvent(new ValidateUserEvent(user));
        publish.publishEvent(new CreateAccountEvent(user));
        publish.publishEvent(new SendEmailEvent(user));

    }
}