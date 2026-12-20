abstract class Notification{
    String recipient;
    Notification(String recipient){
        this.recipient = recipient;
    }
    abstract void send();
    void displayRecipient(){
        System.out.println("Recipient : "+ recipient);
    }
}

interface Trackable{
    default void track(){
        System.out.println("Tracking Notification...");
    }
}

class EmailNotification extends Notification implements Trackable{
    EmailNotification(String recipient){
        super(recipient);
    }
    @Override
    void send(){
        System.out.println("Email sent successfully!");
    }
}

public class NotificationSystem{
    public static void main(String[] args){
        EmailNotification obj = new EmailNotification("jayant@example.com");
        obj.displayRecipient();
        obj.send();
        obj.track();

    }
}