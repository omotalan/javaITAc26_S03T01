# EXPLICACIO

## Quins mètodes no tenen sentit per a algunes de les classes?
MachineActions tenia 5 mètodes que no serveixen per a totes les màquines:
- heat() i cool() no encaixen amb la WashingMachine (no escalfa ni refreda com l'aire condicionat)
- wash() no encaixa amb l'AirConditioner (l'aire no lava robes).

## Com he refactoritzat la interfície en interfícies més petites:
He dividit la gran interfície en interfícies petites amb una responsabilitat cada una:
- OnOff (turnOn/turnOff)
- Heat (heat)
- Cool (cool)
- Wash (wash)

Així cada interfície descriu una capacitat concreta i es pot combinar sense imposar mètodes inútils.

## Com fa cada classe implementar només les interfícies que necessita:
WashingMachine implementa només OnOff i Wash, perquè s'encén/apaga i lava, però no escalfa ni refreda.
AirConditioner implementa OnOff, Heat i Cool, perquè s'encén/apaga i escalfa/refreda, però no lava.
Així cada classe només fa el que li toca.