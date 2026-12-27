package Customer_Master_Deduplication;

import java.util.Locale;

public class StringOperations {
    public static String cleanName(String name)
    {
        return name.trim();
    }
    public static String normalizeEmail(String email)
    {
        return email.trim().toLowerCase(Locale.ROOT);
    }
    public static String splitName(String fullName)
    {
        String[] names=fullName.trim().split(" ");
        System.out.println("FirstName: "+names[0]);
        if(names.length >1)
        {
            System.out.println("LastName: "+names[names.length-1]);
        }
        return "Need to be split";
    }
    public static String maskNumber(String phoneNo)
    {
        if(phoneNo.length()<4)
        {
            return "Invalid number";
        }
        String last=phoneNo.substring(phoneNo.length()-4);
        return "XXXXXX"+last;
    }
}
