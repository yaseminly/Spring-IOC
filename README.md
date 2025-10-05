# TP - Inversion de Contrôle & Injection de Dépendances (IoC / DI)

Ce projet illustre les principes de l’inversion de contrôle et de l’injection de dépendances en Java avec le framework **Spring**.

## 🧩 Objectif
Comprendre comment déléguer la création et la gestion des dépendances à Spring, au lieu d’instancier directement les objets avec `new`.

## 🏗️ Architecture
- **dao** : contient l’interface `ICalcul` et ses implémentations `CalculV1` / `CalculV2`
- **metier** : contient `IGestion` et `Gestion` qui utilise `ICalcul`
- **presentation** : contient les classes de test (`PresDynamique`,`PresStatique` `SpringXml`, `SpringAnnotation`)
- **resources** : contient le fichier `SpringConfig.xml`


