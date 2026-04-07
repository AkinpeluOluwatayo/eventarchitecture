package enterprise.shopflow.processors;


import enterprise.shopflow.events.processing.CreateAccountEvent;

import enterprise.shopflow.model.User;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class AccountProcessor {
    @EventListener
    public void handleAccountCreation(CreateAccountEvent account) {
        User user = account.getUser();
    }

}
