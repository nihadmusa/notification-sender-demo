package az.myapp.notificationsenderdemo.sender;

import az.myapp.notificationsenderdemo.model.Notification;
import org.springframework.stereotype.Component;

@Component
public class SMSSender implements NotificationSender {
    @Override
    public String send(Notification notification) {
        return "SMS sent to: " + notification.getRecipient()
                + "Body: " + notification.getBody();
    }
}
