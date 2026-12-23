package cat.itacademy.solid.s;

import java.math.BigDecimal;

public class InvoiceCalculator {
    static BigDecimal calculateInvoiceTotal(Invoice invoice) {
        BigDecimal total = new BigDecimal("0.00");
        for (InvoiceLine line : invoice.lines()) {
            BigDecimal lineTotal = line.unitPrice()
                    .multiply(BigDecimal.valueOf(line.quantity()));
            total = total.add(lineTotal);
        }
        return total;
    }

    static StringBuilder calculateLineTotals(Invoice invoice) {
        String lineSeparator = System.lineSeparator();
        StringBuilder lineText = new StringBuilder();
        for (InvoiceLine line : invoice.lines()) {
            BigDecimal lineTotal = line.unitPrice()
                    .multiply(BigDecimal.valueOf(line.quantity()));
            lineText.append(line.description())
                    .append(" - ").append(line.quantity())
                    .append(" x ").append(line.unitPrice())
                    .append(" = ").append(lineTotal)
                    .append(lineSeparator);
        }

        return lineText;
    }
}
