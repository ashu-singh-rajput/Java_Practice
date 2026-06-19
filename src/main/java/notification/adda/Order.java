package notification.adda;

import notificationAll.NotificationAll;

// This code i performed two way to dependency injection through Constructor and Setter ;

public class Order {
    NotificationAll notification;

    public Order(NotificationAll notification){
        this.notification=notification;

    }

    public void orders(){
        System.out.println("Your order is in waiting ");
        notification.notification();
    }
//    public void  setNotification(NotificationAll notification){
//        this.notification=notification;
//    }

}
