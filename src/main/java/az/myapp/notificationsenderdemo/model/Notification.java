package az.myapp.notificationsenderdemo.model;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Builder
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Notification {
    String title;
    String body;
    String recipient;
    Priority priority;
    NotificationType type;
}
