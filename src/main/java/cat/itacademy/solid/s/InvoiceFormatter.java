package cat.itacademy.solid.s;

import static cat.itacademy.solid.s.InvoiceCalculator.calculateInvoiceTotal;
import static cat.itacademy.solid.s.InvoiceCalculator.calculateLineTotals;

public class InvoiceFormatter {
    static StringBuilder formatInvoice(Invoice invoice) {
        String lineSeparator = System.lineSeparator();
        StringBuilder text = new StringBuilder();
        text.append("INVOICE").append(lineSeparator);
        text.append("Number: ").append(invoice.number()).append(lineSeparator);
        text.append("Customer: ").append(invoice.customerName()).append(lineSeparator);
        text.append(lineSeparator);

        text.append(calculateLineTotals(invoice));
        text.append(lineSeparator).append("TOTAL: ").append(calculateInvoiceTotal(invoice));

        return text;
    }
}
