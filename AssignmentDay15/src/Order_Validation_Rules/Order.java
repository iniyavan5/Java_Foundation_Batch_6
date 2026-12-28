package Order_Validation_Rules;

public class Order {
    private int id;
    private double amount;
    private String pincode;
    private boolean stockAvailable;
    private boolean couponExpired;
    private String paymentMode;

    public Order(int id,double amount, String pincode, boolean stockAvailable,
                 boolean couponExpired, String paymentMode) {
        this.id=id;
        this.amount = amount;
        this.pincode = pincode;
        this.stockAvailable = stockAvailable;
        this.couponExpired = couponExpired;
        this.paymentMode = paymentMode;
    }

    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getPincode() {
        return pincode;
    }

    public boolean isStockAvailable() {
        return stockAvailable;
    }

    public boolean isCouponExpired() {
        return couponExpired;
    }

    public String getPaymentMode() {
        return paymentMode;
    }
}
