package Retail_Inventory_Manager;

import java.util.ArrayDeque;

public class ActivityLog {
    ArrayDeque<StockActivity> activities = new ArrayDeque<>();

    public void addActivity(StockActivity activity)
    {
        activities.addFirst(activity);
        if (activities.size() > 10)
        {
            activities.removeLast();
        }
    }
    public void displayActivities()
    {

        System.out.println("\nRecent Stock Activities:");
        for (StockActivity activity : activities) {
            System.out.println(activity);
        }
    }
}
