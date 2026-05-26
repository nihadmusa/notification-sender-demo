package az.myapp.notificationsenderdemo.sender;

import az.myapp.notificationsenderdemo.model.Notification;
import org.springframework.stereotype.Component;

@Component
public class EmailSender implements NotificationSender{
    @Override
    public String send(Notification notification) {
        return "Email sent to: " + notification.getRecipient()
                + "Title: " + notification.getTitle();
    }
}
