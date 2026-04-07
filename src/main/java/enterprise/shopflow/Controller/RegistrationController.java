package enterprise.shopflow.Controller;

import enterprise.shopflow.events.registration.UserRegistrationEvent;
import enterprise.shopflow.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/elroi/register")
@RequiredArgsConstructor
public class RegistrationController {

    private final ApplicationEventPublisher publisher;

    @PostMapping
    public String register(@RequestBody User user) {

        publisher.publishEvent(new UserRegistrationEvent(user));

        return "Registration is on going";
    }
}