import java.time.LocalDateTime;

class NotificationManager {

    private CustomQueue<Notification> notifications;

    public NotificationManager() {
        notifications = new CustomQueue<>();
    }

    public void addNotification(String message) {

        Notification notification =
                new Notification(
                        message,
                        LocalDateTime.now().toString()
                );

        notifications.enqueue(notification);
    }

    public Notification getNextNotification() {
        return notifications.dequeue();
    }

    public boolean hasNotifications() {
        return !notifications.isEmpty();
    }
}


