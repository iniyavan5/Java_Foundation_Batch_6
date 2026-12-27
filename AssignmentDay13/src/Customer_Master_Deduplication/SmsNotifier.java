package Customer_Master_Deduplication;

public class SmsNotifier implements Notifier{
    @Override
    public void sendMessage(String message)
    {
        System.out.println("SendingSms: "+message);
    }
}
