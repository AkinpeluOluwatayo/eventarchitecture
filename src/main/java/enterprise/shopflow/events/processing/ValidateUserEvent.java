package enterprise.shopflow.events.processing;

import enterprise.shopflow.model.User;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ValidateUserEvent {
    private final User user;
}
