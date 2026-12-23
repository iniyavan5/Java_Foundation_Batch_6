package Insurance_Policy_Hierarchy;

public class Main {
    public static void main(String[] args)
    {
        Policy[] policies=new Policy[8];
        policies[0] = new MotorPolicy();
        policies[1] = new HealthPolicy();
        policies[2] = new TravelPolicy();
        policies[3] = new MotorPolicy();
        policies[4] = new HealthPolicy();
        policies[5] = new TravelPolicy();
        policies[6] = new MotorPolicy();
        policies[7] = new HomePolicy();
        for (int i = 0; i < policies.length; i++)
        {
            System.out.println("Policy " + (i + 1));
            System.out.println("Premium: " + policies[i].calculatePremium());
        }
        int[][] premium2D = {
                {10000, 15000, 12000},
                {20000, 18000, 16000},
                {12000, 14000, 11000}
        };

        System.out.println("2D Array Collection");
        for (int i = 0; i < premium2D.length; i++)
        {
            int total = 0;
            for (int j = 0; j < premium2D[i].length; j++)
            {
                total = total + premium2D[i][j];
            }
            System.out.println("Region " + (i + 1) + ": " + total);
        }
        int[][] premium1 = {
                {10000, 15000, 12000},
                {20000, 18000},
                {12000, 14000, 11000, 13000}
        };
        System.out.println("\nJagged Array Collection");
        for (int i = 0; i < premium1.length; i++)
        {
            int total = 0;
            for (int j = 0; j < premium1[i].length; j++)
            {
                total = total + premium1[i][j];
            }
            System.out.println("Region " + (i + 1) + ": " + total);
        }
    }
}
