package cat.itacademy.solid.s;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static cat.itacademy.solid.s.InvoiceFormatter.formatInvoice;

public class InvoiceService {

    public void saveToFile(Invoice invoice, Path destination) {
        StringBuilder formattedInvoice = formatInvoice(invoice);
        try {
            Files.writeString(destination, formattedInvoice.toString());
        } catch (IOException exception) {
            throw writeFailure(invoice, exception);
        }
    }

    private UncheckedIOException writeFailure(Invoice invoice, IOException exception) {
        return new UncheckedIOException(
                "Could not save invoice: " + invoice.number(),
                exception
        );
    }
}
