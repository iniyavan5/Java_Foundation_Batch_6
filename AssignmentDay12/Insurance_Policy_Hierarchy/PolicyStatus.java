package Insurance_Policy_Hierarchy;

public enum PolicyStatus {
    DRAFT,
    ACTIVE,
    LAPSED,
    CANCELLED;

    public static final String statuscheck(String status)
    {
        if(status.equals( PolicyStatus.ACTIVE))
        {
            System.out.println("Policy id active");
        }
        return "Invalid Policy";
    }
}

