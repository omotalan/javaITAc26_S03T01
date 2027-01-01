# EXPLICACIO

## Jerarquia que trenca el comportament esperat:
El problema és Ghost amb Character. La versió original tenia un takeDamage() per defecte a Character que
funcionava, però Ghost el sobrescrivia llançant UnsupportedOperationException, trencant el programa.

## Refactoritzat perquè les subclasses siguin substituïbles:
He fet Character i takeDamage() abstractes, sense comportament per defecte que contradigui les subclasses.
A més, he introduït la interfície DamageStrategy per garantir el contracte a baix de Character: sempre s'executa
una conducta definida, al mateix temps que Warrior manté la seva lógica

## Abstraccions i polimorfisme:
L'abstracció és la interfície DamageStrategy; Character la implementa i les subclasses aporten
els seus comportaments individuals. El polimorfisme permet cridar takeDamage() sobre una referència genèrica.