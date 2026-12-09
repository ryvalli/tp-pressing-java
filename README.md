# TP Pressing (Java)

Projet de TP du module CPO (programmation orientée objet en Java), EPF, 2e année, 2026-2027.
Réalisé en binôme avec Jérémi.

## Contexte

Un pressing veut un petit programme pour gérer ses clients et les vêtements qu'ils déposent.
Chaque vêtement a une catégorie (A, B ou C) et reçoit une prestation : standard, express ou intensive.
Le prix dépend de la catégorie et des phases de nettoyage (lavage, séchage, détachage, repassage).

## Objectifs

- Modéliser le pressing avec des classes : `Etablissement`, `Client`, `Depot`, `Prestation`.
- Utiliser l'héritage : `PrestationStandard`, `PrestationExpress` et `PrestationIntensive` héritent de `Prestation`
  et redéfinissent les phases dont le prix change.
- Garder les données d'une exécution à l'autre grâce à des fichiers texte.

## Fonctionnalités réalisées

Un menu en console propose :

1. Déposer des vêtements : le client est créé s'il est nouveau, puis on ajoute une ou plusieurs prestations avec leur prix.
2. Récupérer des vêtements : le programme affiche ce que le client doit récupérer et note la date de récupération.
3. Lister les dépôts d'une date.
4. Lister les dépôts d'un client entre deux dates.
5. Afficher l'établissement : tarifs, clients et dépôts.
0. Quitter : les clients et les dépôts sont sauvegardés.

Les dépôts sont numérotés et datés automatiquement.
Au démarrage, le programme recharge `clients.txt` puis `depots.txt` ; en quittant, il les réécrit.

## Technologies utilisées

- Java (JDK 26, celui fourni avec NetBeans)
- NetBeans (projet Ant)
- Git et GitHub pour suivre les versions du projet

## Ouvrir et lancer le projet

1. Cloner le dépôt : `git clone https://github.com/ryvalli/tp-pressing-java.git`
2. Dans NetBeans : *File > Open Project*, puis choisir le dossier `tp-pressing-java`.
3. Lancer avec *Run Project* (F6). Le programme lit et écrit `clients.txt` et `depots.txt` à la racine du projet.

Le code source est dans `src/tppressing/` ; le programme principal est `Tppressing.java`.

## Historique

L'historique des commits reprend les rendus successifs du TP, du squelette des classes jusqu'à la version finale.
