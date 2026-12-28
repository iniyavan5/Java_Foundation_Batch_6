package Order_Validation_Rules;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

public class App {
    public static void main(String[] args) {
        System.out.println("\nTask1");
        Predicate<Order> amountCheck = order -> order.getAmount() > 0;
        Predicate<Order> pincodeCheck = order -> order.getPincode().matches("\\d{6}");
        Predicate<Order> stockCheck = order -> order.isStockAvailable();
        Predicate<Order> couponCheck = order -> !order.isCouponExpired();
        Predicate<Order> paymentCheck = order ->
                order.getPaymentMode().equals("UPI") ||
                        order.getPaymentMode().equals("CARD") ||
                        order.getPaymentMode().equals("COD");
        System.out.println("\nTask2");
        Predicate<Order> validOrder = amountCheck
                .and(pincodeCheck)
                .and(stockCheck)
                .and(couponCheck)
                .and(paymentCheck);

        List<Order> orders = new ArrayList<>();

        orders.add(new Order(101,1500, "600001", true, false, "UPI"));
        orders.add(new Order(102,2000, "600002", true, false, "CARD"));
        orders.add(new Order(103,-500, "600003", true, false, "COD"));
        orders.add(new Order(104,1000, "123", true, false, "UPI"));
        orders.add(new Order(105,2500, "600004", false, false, "CARD"));
        orders.add(new Order(106,3000, "600005", true, true, "COD"));
        orders.add(new Order(107,1800, "600006", true, false, "CASH"));
        orders.add(new Order(108,500, "600007", true, false, "UPI"));
        orders.add(new Order(109,0, "600008", true, false, "CARD"));
        orders.add(new Order(110,4000, "600009", true, false, "COD"));
        System.out.println("Valid Orders:");
        orders.stream()
                .filter(validOrder)
                .forEach(order -> System.out.println(order.getAmount()));
        System.out.println("Orders with UPI or CARD:");
        orders.stream()
                .filter(order -> order.getPaymentMode().equals("UPI")
                        || order.getPaymentMode().equals("CARD"))
                .forEach(order -> System.out.println(order.getAmount()));
        System.out.println("Orders with unavailable stock:");
        orders.stream()
                .filter(stockCheck.negate())
                .forEach(order -> System.out.println(order.getAmount()));
        System.out.println("\nTask3");
        Function<Order, Double> getAmount = order -> order.getAmount();
        BiFunction<Double, Double, Double> addTax = (amount, tax) ->
                amount + (amount * tax / 100);
        UnaryOperator<Double> discount = amount -> amount - (amount * 10 / 100);
        double taxPercentage = 18;
        for (Order order : orders)
        {
            double amount = getAmount.apply(order);
            double discountedAmount = discount.apply(amount);
            double payableAmount = addTax.apply(discountedAmount, taxPercentage);
            System.out.println("Original Amount: " + amount);
            System.out.println("After Discount: " + discountedAmount);
            System.out.println("Payable Amount: " + payableAmount);
        }
        System.out.println("\nTask4");
        List<Order> orders1 = new ArrayList<>();
        orders1.add(new Order(101, 1500, "600001", true, false, "UPI"));
        orders1.add(new Order(102, 2000, "600002", true, false, "CARD"));
        orders.add(new Order(103, 2500, "600003", true, false, "COD"));
        OrderService service = new OrderService(orders);
        Optional<Order> result = service.findOrderById(101);
        result.map(order -> order.getAmount())
                .ifPresent(amount -> System.out.println("Order Amount: " + amount));
        Order order1 = service.findOrderById(105)
                .orElse(new Order(0, 0, "", false, false, ""));
        System.out.println("Order Amount: " + order1.getAmount());
        Order foundOrder = service.findOrderById(102)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        System.out.println("Found Order: " + foundOrder.getId());
        System.out.println("\nTask5");
        Runnable task = () -> System.out.println("Order processing started");
        task.run();
        int orderId = 101;
        Runnable task1 = () -> {System.out.println("Processing Order: " + orderId);};
        task1.run();
    }
}
