package notification.adda;

import notificationAll.NotificationAll;
import notificationAll.SpamNotification;
import notificationAll.WhatsappNotification;


// This program use Dependency injection perform in two way :
//getter setter and
// Constructor

public class Main {
    public static void main(String[] args) {
        NotificationAll notification = new SpamNotification();
        Order order = new Order(notification);
       // order.setNotification(notification);
        order.orders();
    }
}