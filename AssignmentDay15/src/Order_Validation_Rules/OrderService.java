package Order_Validation_Rules;

import java.util.List;
import java.util.Optional;

public class OrderService {

    private List<Order> orders;
    public OrderService(List<Order> orders)
    {
        this.orders = orders;
    }
    public Optional<Order> findOrderById(int id)
    {
        for (Order order : orders)
        {
            if (order.getId() == id)
            {
                return Optional.of(order);
            }
        }
        return Optional.empty();
    }
}