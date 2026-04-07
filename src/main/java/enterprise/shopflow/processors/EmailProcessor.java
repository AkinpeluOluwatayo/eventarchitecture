package enterprise.shopflow.processors;

import enterprise.shopflow.events.processing.SendEmailEvent;
import enterprise.shopflow.model.User;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class EmailProcessor {

    @EventListener
    public void handleEmailSending(SendEmailEvent email) {
        User user = email.getUser();
    }
}
