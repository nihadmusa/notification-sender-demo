package az.myapp.notificationsenderdemo.sender;

import az.myapp.notificationsenderdemo.model.Notification;

public interface NotificationSender {
    String send(Notification notification);
}
