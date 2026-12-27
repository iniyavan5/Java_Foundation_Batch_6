package Customer_Master_Deduplication;

public class EmailNotifier implements Notifier{
    @Override
    public void sendMessage(String message)
    {
        System.out.println("SendingEmail: "+message);
    }
}
