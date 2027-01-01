# EXPLICACIO

## NOTA IMPORTANT:
He creat la classe Clavichord sense implementar la interfície Instrument a propòsit
per demostrar l'error i llançar l'excepció "Unknown instrument".

## Quina part del codi és massa exposada a modificacions (codi original):
El mètode play(String) utilitza una cadena de if-else sobre el nom de l'instrument. Cada vegada que s'afegeix
un instrument nou cal modificar aquest mateix mètode, violant el principi obert/tancat: afegir un instrument
obliga a tocar codi que ja funciona.

## Com he refactoritzat-ho per fer-ho extensible sense alterar el comportament:
He creat la interfície Instrument amb el mètode play(). Cada instrument és una classe pròpia que implementa
aquesta interfície (Guitar, Drums, Piano, Clavichord). L'InstrumentPlayer no té if-else: rep qualsevol objecte
Instrument i crida play(). Per afegir un instrument només cal crear una nova classe sense tocar el codi existent.

## Abstraccions i polimorfisme per fer el codi flexible i robust:
Abstracció: la interfície Instrument, que defineix el contracte comú sense detalls d'implementació.
L'InstrumentPlayer depèn d'aquesta abstracció, no de classes concretes.

Polimorfisme: el play() executa el comportament correcte de cada instrument en temps d'executió, sense saber
quin tipus concret és.