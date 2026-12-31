## Què fa el mètode saveToFile()

El mètode rep una factura (Invoice) i una ruta de destí (Path) i s'encarrega de tot el procés de la factura:

- genera un missatge de text amb el contingut de la factura
- calcula el total final
- escriu aquest text al fitxer indicat
- Si l'escriptura falla, encapsula la IOException en una UncheckedIOException amb el número de factura per poder-la identificar.

## Responsabilitats específiques del codi

1. Càlcul dels imports (línies 19-24, 25-29)
   BigDecimal total = new BigDecimal( 0.00 ); bucle for, unitPrice().multiply(...), total.add(lineTotal)
   Calcula el subtotal de cada línia (preu unitari × quantitat) i el total general de la factura. És lògica de negoci financera.

2. Serialització / format del text (línies 12-18, 25-29, 32)
   StringBuilder, text.append( INVOICE ), text.append( Number: ... ), text.append( TOTAL: ... )
   Converteix les dades de la factura en una representació textual concreta (capçalera, format de cada línia, separadors, etiqueta TOTAL). És presentació.

3. Persistència en fitxer (línies 34-35)
   Files.writeString(destination, text.toString());
   Escriu el contingut generat al sistema de fitxers en la ruta donada. És accés a dades / E/S.

4. Gestió d'errors i traducció d'excepcions (línies 36-41)
   catch (IOException exception) { throw new UncheckedIOException( Could not save invoice: + invoice.number(), exception); }
   Captura l'error d'E/S, afegeix context (número de factura) i el llança com a excepció no controlada. És política de gestió d'errors.

## Per què són responsabilitats diferents

Cadascuna té un motiu diferent per al qual podria canviar de forma independent:

1. Càlcul canvia si canvien les regles de negoci, o si el subtotal s'ha de calcular diferentment
2. Format de text canvia si algú vol un nou format de factura o de fitxer
3. Persistència canvia si el destí deixa de ser un fitxer local (p. ex., una base de dades)
4. Gestió d'errors canvia si es decideix tractar les excepcions d'una altra manera

Es pot canviar qualsevol d'aquestes parts sense canviar les altres.

## Únic mètode públic vs. única responsabilitat

No. Tenir un únic mètode públic no implica tenir una única responsabilitat, perquè aquest mateix mètode públic pot tenir múltiples responsabilitats, que és el cas aquí.

---

## Responsabilitats, abans i després + responsabilitat de cada component resultant

1. Càlcul dels imports (subtotal per línia i total general)
   Abans: bucle for que calculava el total de la factura, incloent-hi cada línia
   Després: Classe InvoiceCalculator amb els mètodes calculateInvoiceTotal i calculateLineTotals
   Responsabilitat: calcula el total de cada línia separat del càlcul del total de la factura

2. Serialització / format del text TXT (capçalera, línies, etiqueta TOTAL, salts de línia)
   Abans: Seqüència de strings concatenades i barrejades amb el càlcul del total
   Després: Classe InvoiceFormatter amb mètode formatInvoice
   Responsabilitat: formata la factura en un format textual

3. Persistència en fitxer (Files.writeString al destí rebut)
   Abans: saveToFile feia el formatatge, càlcul del total i escriptura al fitxer
   Després: Mètode públic saveToFile només com a coordinador
   Responsabilitat: escriu la factura al sistema de fitxers

4. Gestió d'errors i traducció d'excepcions (catch IOException → UncheckedIOException amb número de factura)
   Abans: catch al mètode saveToFile i lògica dins del catch block
   Després: Excepció privada writeFailure dins del catch block
   Responsabilitat: escriu un missatge d'error al sistema de fitxers

## Operacions de refactoring utilitzades a IntelliJ IDEA

- Extract Method

## Els tests afegits i el comportament que protegeixen

Fitxer UserTest . Cobreixen les mateixes responsabilitats que InvoiceServiceTest , però ho fan específicament a cada mètode, mentre que els tests originals ho fan a través del contracte públic saveToFile() .
