package Customer_Master_Deduplication;

import java.util.Locale;
import java.util.Objects;

public class Customer {
   private final String name;
   private final String email;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email.trim().toLowerCase(Locale.ROOT);
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other)
            return true;
        if(!(other instanceof Customer c))
            return false;
        return email.equals(c.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }
    @Override
    public String toString()
    {
        return "Name: "+name+"Email: "+email;
    }
}
