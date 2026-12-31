# Anàlisi breu:

## Quines operacions necessiten sobre les reserves?
Desar (save) i Trobar/Llistar (find). Cancel·lar (cancel) està subordinada a Desar.

## Per què rebre el repositori pel constructor encara els lliga a H2?
Perquè tant `BookingConsole` com `BookingService` "necessiten" la base de dades H2 amb el codi
actual. No hi ha una abstracció comú (e.g. `BookingRepository` interface)), doncs H2 es fa "obligatori"
dins la pràctica.

## Si tots dos repositoris ofereixen les operacions necessàries, què impedeix passar el de memòria al servei actual?
`InMemoryBookingRepository` no es crida de ningun lloc dins la app ni es podria cridar. Classes d'alt nivell com
`BookingConsole` com `BookingService` depenen de `H2BookingRepository` quan ambdos repositoris deurian dependre
d'una abstracció.

## On s'hauria de decidir quina implementació utilitza l'aplicació?
`BookingApp`

# Completa EXPLICACIO.md amb:

## Les dependències inicials i el problema concret que provocava cadascuna.
BookingService dependia de H2BookingRepository directament; BookingConsole també rebia H2BookingRepository.
La lògica de negoci (cancel·lar una reserva) estava lligada a una implementació concreta de base de dades,
i no podia per exemple rebre InMemoryBookingRepository.

BookingService obtenia l’hora amb LocalDateTime.now(), el que feia que el temps no fossi injectable: els
tests no podien fixar-lo i el cas del límit de 24 h era no es podia resoldre.

## El contracte triat i on es construeixen i connecten les implementacions.
El contracte és la interfície BookingRepository, implementat per les classes BookingService i BookingConsole.


## La diferència entre DI i DIP aplicada al teu codi.
Dependency Injection és el mecanisme: les dependències no es creen dins la classe, sinó que arriben des d'una
abstracció "amunt". BookingService rep BookingRepository i Clock pel constructor; BookingConsole rep
BookingRepository, BookingService, ConsoleInput. BookingApp és el compositor: crea la implementació concreta i
la injecta al servei i al consol.

Dependency Inversion Principle és el principi: els mòduls d’alt nivell (el servei i el consol) no han de dependre
de classes de baix nivell (H2 o la mapa en memòria); tots han de dependre d’abstraccions.

## Com controles el temps i quins casos protegeixen els tests.
BookingService rep un Clock al constructor i fa LocalDateTime.now(clock) a cancelBooking, en lloc de
LocalDateTime.now(). A l’aplicació real es passa Clock.systemDefaultZone(); als tests, un Clock.fixed(...).


## Les operacions de refactoring i els commits que mostren el procés.
1. 323c71c — feat: create BookingRepository interface
2. b76ef8d — refactor: change repository classes to implement new interface
3. 70db634 — refactor: change BookingService class to implement new interface
4. 9b02d3b — fix: make BookingConsole class take different persistence input option
5. 754f8dc — refactor: make BookingApp class take different persistence input options
6. 9c23f15 — refactor: inject Clock dependency on BookingService class
7. c2aac78 — refactor: pass Clock object to BookingApp
8. 75757be — refactor: pass Clock objects to tests