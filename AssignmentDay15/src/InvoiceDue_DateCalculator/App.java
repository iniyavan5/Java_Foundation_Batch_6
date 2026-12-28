package InvoiceDue_DateCalculator;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.*;

public class App {
    public static LocalDate nextWorkingDay(LocalDate date, Set<LocalDate> holidays)
    {
        LocalDate nextDay = date.plusDays(1);
        while (nextDay.getDayOfWeek() == DayOfWeek.SATURDAY ||
                nextDay.getDayOfWeek() == DayOfWeek.SUNDAY ||
                holidays.contains(nextDay))
        {
            nextDay = nextDay.plusDays(1);
        }
        return nextDay;
    }
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        List<Invoice> invoices = new ArrayList<>();
        invoices.add(new Invoice(101, LocalDate.of(2026, 10, 1), 5000));
        invoices.add(new Invoice(102, LocalDate.of(2026, 11, 1), 8000));
        invoices.add(new Invoice(103, LocalDate.of(2026, 12, 1), 3000));
        invoices.add(new Invoice(104, LocalDate.of(2026, 12, 10), 6000));
        invoices.add(new Invoice(105, LocalDate.of(2026, 12, 20), 4000));

        System.out.println("\nTask1");
        for (Invoice invoice : invoices)
        {
            LocalDate dueDate = invoice.getDueDate();
            long overdueDays = invoice.getOverdueDays(today);
            System.out.println("Invoice ID: " + invoice.getId());
            System.out.println("Invoice Date: " + invoice.getInvoiceDate());
            System.out.println("Due Date: " + dueDate);
            System.out.println("Overdue Days: " + overdueDays);
            System.out.println();
        }
        System.out.println("\nTask2");
        LocalDateTime utcTime = LocalDateTime.of(2026, 12, 28, 10, 0);
        ZonedDateTime utc = utcTime.atZone(ZoneId.of("UTC"));
        ZonedDateTime kolkata = utc.withZoneSameInstant(ZoneId.of("Asia/Kolkata"));
        ZonedDateTime newYork = utc.withZoneSameInstant(ZoneId.of("America/New_York"));
        System.out.println("UTC Time: " + utc);
        System.out.println("Kolkata Time: " + kolkata);
        System.out.println("New York Time: " + newYork);
        Instant instant = utc.toInstant();
        System.out.println("Instant: " + instant);
        System.out.println("LocalDateTime: " + utc.toLocalDateTime());

        System.out.println("\nTask3");
        Set<LocalDate> holidays = new HashSet<>();
        holidays.add(LocalDate.of(2026, 12, 30));
        holidays.add(LocalDate.of(2027, 1, 1));
        LocalDate date = LocalDate.of(2026, 12, 29);
        LocalDate workingDay = nextWorkingDay(date, holidays);
        System.out.println("Given Date: " + date);
        System.out.println("Next Working Day: " + workingDay);

        System.out.println("\nTask4");
        DateTimeFormatter format1 = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        DateTimeFormatter format2 = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        try {
            LocalDate date1 = LocalDate.parse("28-12-2026", format1);
            LocalDate date2 = LocalDate.parse("2026/12/28", format2);
            System.out.println("First Date: " + date1);
            System.out.println("Second Date: " + date2);
            System.out.println("Formatted Date: " + date1.format(format2));
        }
        catch (DateTimeParseException e)
        {
            System.out.println("Invalid date format");
        }

        System.out.println("\nTask5");
        Supplier<LocalDate> dateSupplier = () -> LocalDate.now();
        Consumer<Invoice> invoiceConsumer = invoice ->
                System.out.println("Invoice ID: " + invoice.getId());
        BiPredicate<Invoice, LocalDate> overdueCheck =
                (invoice, currentDate) -> currentDate.isAfter(invoice.getDueDate());
        LocalDate currentDate = dateSupplier.get();
        System.out.println("Current Date: " + currentDate);
        List<Invoice> overdueInvoices = new ArrayList<>();
        for (Invoice invoice : invoices)
        {
            invoiceConsumer.accept(invoice);
            if (overdueCheck.test(invoice, currentDate))
            {
                overdueInvoices.add(invoice);
            }
        }
        overdueInvoices.sort((a, b) ->Long.compare(b.getOverdueDays(currentDate),
                        a.getOverdueDays(currentDate)));

        System.out.println("\nOverdue Invoices:");
        for (Invoice invoice : overdueInvoices)
        {
            System.out.println("Invoice ID: " + invoice.getId());
            System.out.println("Overdue Days: " + invoice.getOverdueDays(currentDate));
        }
    }
}

