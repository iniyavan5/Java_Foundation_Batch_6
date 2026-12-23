package Insurance_Policy_Hierarchy;

abstract class Policy {
    abstract double calculatePremium();
    private String policyNumber;
    public void setPolicyNumber(String policyNumber)
    {
        if(policyNumber !=null && !policyNumber.isEmpty())
        {
            this.policyNumber=policyNumber;
        }
        System.out.println("Invalid policy number");
    }

    public String getPolicyNumber() {
        return policyNumber;
    }
}

