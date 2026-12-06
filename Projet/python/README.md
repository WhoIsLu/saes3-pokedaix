# Ordonnancement de processus : partie Python

Ce programme simule l'ordonnancement d'une liste de processus avec deux politiques, FIFO et Round Robin. Il tient compte de la RAM et de l'énergie renouvelable disponibles à chaque instant, puis écrit les résultats et les métriques dans des fichiers CSV.

Il fonctionne seul, sans l'application Java.

## Prérequis

Python 3 (testé avec Python 3.14). Aucune bibliothèque à installer : le code n'utilise que la bibliothèque standard.

## Lancer le programme

Ouvrir un terminal dans le dossier `Projet/python`, puis taper :

```
python Code/main.py
```

La commande doit être lancée depuis `Projet/python` et non depuis `Code/`, sinon le programme ne trouve pas `Inputs/config.txt`.

Pour chaque algorithme, le terminal indique si les contraintes de RAM et d'énergie sont respectées, puis les fichiers de résultats sont écrits dans `Outputs/`.

## Choisir le test et les paramètres

Tout se règle dans `Inputs/config.txt`. Pour changer de test, remplacer le nom du dossier (par exemple `Test03` par `Test01`) sur ces trois lignes :

```
fichier_processus = Test01/processus.csv
fichier_ressources = Test01/ressources.json
energie = Test01/energie.csv
```

Les autres lignes utiles :

- `algorithmes = FIFO,RR` : les politiques à exécuter (`FIFO`, `RR` ou les deux) ;
- `quantum = 2` : le quantum de temps du Round Robin ;
- les lignes `fichier_...` suivantes : les noms des fichiers de sortie.

## Jeux de test fournis

| Test | Processus | Processeurs | Ce qu'il montre |
| :--- | :--- | :--- | :--- |
| Test01 | 3 | 2 | Cas de base : pas d'énergie avant l'instant 6, puis un pic vers midi |
| Test02 | 4 | 2 | Énergie irrégulière, qui baisse pendant l'exécution |
| Test03 | 5 | 1 | Un seul processeur : la différence entre FIFO et Round Robin se voit nettement |

Chaque dossier contient `processus.csv`, `ressources.json` et `energie.csv`.

## Fichiers produits

Dans `Outputs/` :

- `resultats_fifo_global.csv` et `resultats_roundrobin_global.csv` : une ligne par processus, avec sa date de soumission, de début, de fin et sa RAM ;
- `resultats_fifo_allocations.csv` et `resultats_roundrobin_allocations.csv` : une ligne par passage sur un processeur, avec les dates de début et de fin et le processeur utilisé ;
- `metriques.csv` : une ligne par algorithme, avec le temps d'attente moyen, le temps de réponse moyen, le makespan, l'énergie consommée, l'énergie disponible et le taux d'utilisation.

## Organisation du code

```
Code/
  main.py               lit la configuration, lance les algorithmes et écrit les résultats
  lecture.py            lecture de config.txt, des CSV et du JSON
  ecriture.py           écriture des résultats, vérification des contraintes, calcul des métriques
  Ordonnancement/
    FIFO.py             politique FIFO
    RoundRobin.py       politique Round Robin
    Contraintes.py      contraintes de RAM et d'énergie
Inputs/                 config.txt et un dossier par test
Outputs/                fichiers de résultats
```
