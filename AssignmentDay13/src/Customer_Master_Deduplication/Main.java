package Customer_Master_Deduplication;

public class Main {
    public static void main(String[] args)
    {

        CustomerRecord r1 = new CustomerRecord("Arun", "ARUN@gmail.com");
        CustomerRecord r2 = new CustomerRecord("Arun Kumar", "arun@gmail.com");
        System.out.println(r1);
        System.out.println(r2);
        System.out.println("Are they equal? " + r1.equals(r2));
        System.out.println("HashCode 1: " + r1.hashCode());
        System.out.println("HashCode 2: " + r2.hashCode());
        Notifier email=new EmailNotifier();
        email.sendMessage("There is message from email");
        email.notificationStatus();
        Notifier sms=new SmsNotifier();
        sms.sendMessage("There is message from sms");
        sms.notificationStatus();
        Notifier.helper();
    }
}
