package enterprise.shopflow.events.registration;

import enterprise.shopflow.model.User;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class UserRegistrationEvent {
    private final User user;
}