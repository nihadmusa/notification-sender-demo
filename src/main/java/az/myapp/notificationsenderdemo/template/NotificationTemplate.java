package az.myapp.notificationsenderdemo.template;

import az.myapp.notificationsenderdemo.model.Notification;
import az.myapp.notificationsenderdemo.model.NotificationType;
import az.myapp.notificationsenderdemo.model.Priority;
import org.springframework.stereotype.Component;

@Component
public class NotificationTemplate {
    public Notification welcome(String recipient){
        return Notification.builder()
                .title("WELCOME!")
                .body("Welcome to my platform")
                .recipient(recipient)
                .type(NotificationType.EMAIL)
                .priority(Priority.HIGH)
                .build();
    }
    public Notification reminder(String recipient){
        return Notification.builder()
                .title("REMINDER")
                .body("you should prepare for your exam")
                .recipient(recipient)
                .priority(Priority.MEDIUM)
                .type(NotificationType.PUSH)
                .build();
    }
}
