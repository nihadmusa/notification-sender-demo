package az.myapp.notificationsenderdemo.service;

import az.myapp.notificationsenderdemo.factory.NotificationFactory;
import az.myapp.notificationsenderdemo.model.Notification;
import az.myapp.notificationsenderdemo.sender.NotificationSender;
import az.myapp.notificationsenderdemo.template.NotificationTemplate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationFactory factory;
    private final NotificationTemplate template;

    public String send(Notification notification) {
        NotificationSender sender = factory.getSender(notification.getType());
        return sender.send(notification);
    }

    public String sendFromTemplate(String templateName, String recipient) {
        Notification notification = switch (templateName) {
            case "welcome"  -> template.welcome(recipient);
            case "reminder" -> template.reminder(recipient);
            default -> throw new RuntimeException("Unknown template: " + templateName);
        };
        NotificationSender sender = factory.getSender(notification.getType());
        return sender.send(notification);
    }
}