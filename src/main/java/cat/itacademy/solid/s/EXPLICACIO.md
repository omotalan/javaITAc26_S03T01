## Què fa el mètode saveToFile()
El mètode rep una factura (Invoice) i una ruta de destí (Path) i cuida tot el procés de factura:
- genera un missatge de text amb el contingut de la factura
- calcula el total final
- escriu aquest text al fitxer indicat
- Si l'escriptura falla, encapsula l'IOException en una UncheckedIOException amb el número de factura per a poder identificar-la.

## Responsabilitats especìfiques del codi
1. Càlcul dels imports (línies 19-24, 25-29)
`BigDecimal total = new BigDecimal("0.00"); bucle for, unitPrice().multiply(...), total.add(lineTotal)`
Calcula el subtotal de cada línia (preu unitari × quantitat) i el gran total de la factura. És lògica de negoci financera.

2. Serialització / format del text (línies 12-18, 25-29, 32)
`StringBuilder, text.append("INVOICE"), text.append("Number: ..."), text.append("TOTAL: ...")`
Converteix les dades de la factura en una representació textual concreta (capçalera, format de cada línia, separadors, etiqueta TOTAL). És presentació.

3. Persistència en fitxer (línies 34-35)
`Files.writeString(destination, text.toString());
Escriu el contingut generat al sistema de fitxers en la ruta donada. És accés a dades / E/S.

4. Gestió d'errors i traducció d'excepcions (línies 36-41)
`catch (IOException exception) { throw new UncheckedIOException("Could not save invoice: " + invoice.number(), exception); }`
Captura l'error d'E/S, afegeix context (número de factura) i el llança com a exception no controlada. És política de gestió d'errors.

## Per què són responsabilitats diferents
Cadascuna té un motiu diferent per al qual podria canviar de forma independent:
1. Càlcul canvia si canvien les regles de negoci, o si el subtotal s'ha de calcular diferentment
2. Format de text canvia si algú vol un nou format de factura o de fitxer
3. Persistència canvia si el destí deixa de ser un fitxer local (e.g. base de dades)
4. Gestió d'errors canvia si es decideix tractar les exceptions d'altra mena

Es pot canviar qualsevol una d'aquestes sense canviar les altres.

## Únic mètode públic vs. única responsabilitat
No. Tener un únic mètode públic no implica tenir una única responsabilitat, perquè aquest mateix métode públic
pot tenir múltiples responsabilitats, el que es el cas aquí.

---

## Responsabilitats, abans i després + responsabilitat de cada component resultant

1. Càlcul dels imports (subtotal per línia i gran total)
Abans: for loop que calculava el total de la factura, incluint cada línia
Després: Classe InvoiceCalculator amb els mètodes calculateInvoiceTotal i calculateLineTotals
Responsabilitat: calcula el total de cada lìnia separat del càlcul del total de la factura

2. Serialització / format del text TXT (capçalera, línies, etiqueta TOTAL, salts de línia)
Abans: Sequència de strings concatenades i barrejadas amb el càlcul del total
Després: Classe InvoiceFormatter amb mètode formatInvoice
Responsabilitat: formata la factura en un format textual

3. Persistència en fitxer (Files.writeString al destí rebat)
Abans: saveToFile feia la formatació, càlcul del total i escritura al fitxer
Després: Mètode públic saveToFile nomès com coordinador
Responsabilitat: escriu la factura al sistema de fitxers

4. Gestió d'errors i traducció d'excepcions (catch IOException → UncheckedIOException amb número de factura)
Abans: catch al mètode saveToFile i lògica dintre del catch block 
Després:  Excepció privada writeFailure dintre del catch block
Responsabilitat: escriu un missatge d'error al sistema de fitxers

## Operacions de refactoring utilitzades a IntelliJ IDEA
- Extract Method

## Els tests afegits i el comportament que protegeixen
Fitxer `UserTest`. Cubreixen les mateixes responsabilitats que `InvoiceServiceTest`, però ho fan 
específicament a cada mètode, mentres els tests originals ho fan per mena del contracte pùblic `saveToFile()`.
