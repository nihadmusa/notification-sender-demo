package az.myapp.notificationsenderdemo.sender;

import az.myapp.notificationsenderdemo.model.Notification;
import org.springframework.stereotype.Component;

@Component
public class PushSender implements NotificationSender{
    @Override
    public String send(Notification notification) {
        return "Push sent to: " + notification.getRecipient()
                + "Priority: " + notification.getPriority();
    }
}
