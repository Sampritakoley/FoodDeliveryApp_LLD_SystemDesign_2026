package Service;

import Model.User;

public class NotificationService {

    public void notify(User user, String message) {
        System.out.println("Notification sent to " + user.getName() + ": " + message);
    }
}
