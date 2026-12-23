package Insurance_Policy_Hierarchy;

public class MotorPolicy extends Policy {
    @Override
    double calculatePremium()
    {
        return 5000;
    }
}
