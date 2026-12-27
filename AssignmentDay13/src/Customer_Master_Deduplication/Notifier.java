package Customer_Master_Deduplication;

public interface Notifier {
    void  sendMessage(String message);
    default void notificationStatus()
    {
        System.out.println("Notification service");
    }
    static void helper()
    {
        System.out.println("Customer service");
    }

}
