package Retail_Inventory_Manager;

import java.util.ArrayList;

public class Repository<T extends Identifiable> {

    private ArrayList<T> data = new ArrayList<>();

    public void add(T obj)
    {
        data.add(obj);
    }
    public void display()
    {
        for (T obj : data)
        {
            System.out.println(obj);
        }
    }
    public T findById(String id)
    {
        for (T obj : data)
        {
            if (obj.getId().equals(id))
            {
                return obj;
            }
        }
        return null;
    }
    public void remove(String id)
    {
        T obj = findById(id);
        if (obj != null)
        {
            data.remove(obj);

        }
        else
        {
            System.out.println("Record not found");
        }
    }
}