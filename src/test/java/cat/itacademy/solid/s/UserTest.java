package cat.itacademy.solid.s;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class UserTest {

    private static final Invoice INVOICE = new Invoice(
            "INV-2026-001",
            "Ada Lovelace",
            List.of(
                    new InvoiceLine("Mechanical keyboard", 2, new BigDecimal("50.00")),
                    new InvoiceLine("Wireless mouse", 1, new BigDecimal("25.00"))
            )
    );

    // --- InvoiceCalculator.calculateInvoiceTotal ---

    @Test
    void calculateInvoiceTotalSumsLineTotals() {
        BigDecimal total = InvoiceCalculator.calculateInvoiceTotal(INVOICE);
        assertEquals(new BigDecimal("125.00"), total);
    }

    @Test
    void calculateInvoiceTotalReturnsZeroForEmptyInvoice() {
        Invoice empty = new Invoice("INV-0", "Nobody", List.of());
        BigDecimal total = InvoiceCalculator.calculateInvoiceTotal(empty);
        assertEquals(new BigDecimal("0.00"), total);
    }

    // --- InvoiceCalculator.calculateLineTotals ---

    @Test
    void calculateLineTotalsFormatsEachLine() {
        StringBuilder lines = InvoiceCalculator.calculateLineTotals(INVOICE);
        String lineSeparator = System.lineSeparator();
        String expected = "Mechanical keyboard - 2 x 50.00 = 100.00" + lineSeparator
                + "Wireless mouse - 1 x 25.00 = 25.00" + lineSeparator;
        assertEquals(expected, lines.toString());
    }

    // --- InvoiceFormatter.formatInvoice ---

    @Test
    void formatInvoiceProducesFullText() {
        StringBuilder text = InvoiceFormatter.formatInvoice(INVOICE);
        String lineSeparator = System.lineSeparator();
        String expected =
                "INVOICE" + lineSeparator +
                        "Number: INV-2026-001" + lineSeparator +
                        "Customer: Ada Lovelace" + lineSeparator +
                        lineSeparator +
                        "Mechanical keyboard - 2 x 50.00 = 100.00" + lineSeparator +
                        "Wireless mouse - 1 x 25.00 = 25.00" + lineSeparator +
                        lineSeparator +
                        "TOTAL: 125.00";
        assertEquals(expected, text.toString());
    }

    // --- InvoiceService.writeFailure (exercised through public saveToFile) ---

    @Test
    void saveToFileWrapsWriteFailure(@TempDir Path tempDirectory) {
        UncheckedIOException exception = assertThrows(
                UncheckedIOException.class,
                () -> new InvoiceService().saveToFile(INVOICE, tempDirectory)
        );

        assertEquals("Could not save invoice: INV-2026-001", exception.getMessage());
        assertInstanceOf(FileSystemException.class, exception.getCause());
    }
}
