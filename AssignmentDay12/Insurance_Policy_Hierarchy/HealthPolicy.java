package Insurance_Policy_Hierarchy;

public class HealthPolicy extends Policy {
    @Override
    double calculatePremium()
    {
        return 7000;
    }
}
