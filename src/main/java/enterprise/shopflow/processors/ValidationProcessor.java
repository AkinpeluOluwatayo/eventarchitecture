package enterprise.shopflow.processors;


import enterprise.shopflow.events.processing.ValidateUserEvent;
import enterprise.shopflow.model.User;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class ValidationProcessor {

    @EventListener
    public void onValidateUserEvent(ValidateUserEvent event) {
        User user = event.getUser();
    }


}
