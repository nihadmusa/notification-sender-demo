package az.myapp.notificationsenderdemo.rest;

import az.myapp.notificationsenderdemo.model.Notification;
import az.myapp.notificationsenderdemo.model.NotificationType;
import az.myapp.notificationsenderdemo.model.Priority;
import az.myapp.notificationsenderdemo.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping("/send")
    public String send(@RequestParam String title,
                       @RequestParam String body,
                       @RequestParam String recipient,
                       @RequestParam NotificationType type,
                       @RequestParam Priority priority) {

        Notification notification = Notification.builder()
                .title(title)
                .body(body)
                .recipient(recipient)
                .type(type)
                .priority(priority)
                .build();

        return notificationService.send(notification);
    }


    @PostMapping("/from-template")
    public String fromTemplate(@RequestParam String templateName,
                               @RequestParam String recipient) {
        return notificationService.sendFromTemplate(templateName, recipient);
    }
}