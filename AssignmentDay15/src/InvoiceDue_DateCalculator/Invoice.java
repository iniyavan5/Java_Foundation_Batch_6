package InvoiceDue_DateCalculator;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class Invoice {
    private int id;
    private LocalDate invoiceDate;
    private double amount;

    public Invoice(int id, LocalDate invoiceDate, double amount) {
        this.id = id;
        this.invoiceDate = invoiceDate;
        this.amount = amount;
    }
    public int getId() {
        return id;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDueDate()
    {
        return invoiceDate.plus(Period.ofDays(30));
    }

    public long getOverdueDays(LocalDate today)
    {
        if (today.isAfter(getDueDate()))
        {
            return ChronoUnit.DAYS.between(getDueDate(),today);
        }
        return 0;
    }
}