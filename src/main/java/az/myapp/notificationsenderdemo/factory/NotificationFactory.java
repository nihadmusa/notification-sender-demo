package az.myapp.notificationsenderdemo.factory;

import az.myapp.notificationsenderdemo.model.NotificationType;
import az.myapp.notificationsenderdemo.sender.EmailSender;
import az.myapp.notificationsenderdemo.sender.NotificationSender;
import az.myapp.notificationsenderdemo.sender.PushSender;
import az.myapp.notificationsenderdemo.sender.SMSSender;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotificationFactory {
    private final SMSSender smsSender;
    private final EmailSender emailSender;
    private final PushSender pushSender;

    public NotificationSender getSender(NotificationType type){
        return switch (type){
            case SMS -> smsSender;
            case PUSH -> pushSender;
            case EMAIL -> emailSender;
        };
    }
}
