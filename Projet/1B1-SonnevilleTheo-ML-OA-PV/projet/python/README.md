# Ordonnancement de processus – partie Python

SAÉ S3.01 – Théo Sonneville, Lucie Machiavelli, Anas Ouqua, Vincent Pacoret

Ce programme lit des processus, des ressources et un profil d'énergie verte, puis les ordonnance avec deux politiques : **FIFO** et **Round Robin**. Il respecte deux contraintes : la RAM disponible et l'énergie renouvelable disponible à chaque instant. Il écrit ensuite les résultats et les métriques dans des fichiers CSV.

Il fonctionne seul, sans la partie Java.

## Prérequis

Python 3 (testé avec Python 3.14). Aucune bibliothèque à installer : le code n'utilise que la bibliothèque standard (`json`, `csv`, `os`, `math`).

## Lancer le programme

Ouvrir un terminal **dans le dossier `python`** (celui qui contient `Code`, `Inputs` et `Outputs`), puis taper :

```
python Code/main.py
```

Il n'y a aucun argument à donner. Le programme enchaîne tout seul les tests `Test01`, `Test02` et `Test03`. Pour chacun, il lance les algorithmes listés dans son `config.txt`, puis il affiche dans le terminal si les contraintes sont respectées.

> Attention : le programme doit être lancé depuis le dossier `python`, pas depuis `Code`. Sinon, il ne trouve pas les dossiers `Inputs` et `Outputs`.

## Organisation des dossiers

```
python/
├── Code/
│   ├── main.py              point d'entrée : boucle sur les tests
│   ├── lecture.py           lecture de config.txt, des CSV et du JSON
│   ├── ecriture.py          écriture des résultats et des métriques
│   └── Ordonnancement/
│       ├── FIFO.py
│       ├── RoundRobin.py
│       └── Contraintes.py   contraintes RAM et énergie
├── Inputs/
│   └── Test01/ Test02/ Test03/
│       ├── config.txt
│       ├── processus.csv
│       ├── ressources.json
│       └── energie.csv
├── Outputs/
│   └── Test01/ Test02/ Test03/
│       ├── resultats_fifo_global.csv
│       ├── resultats_fifo_allocations.csv
│       ├── resultats_roundrobin_global.csv
│       ├── resultats_roundrobin_allocations.csv
│       └── metriques.csv
├── Documents_Tests_Python_S3.A.01.pdf
└── README.md
```

## Fichiers de sortie

- **resultats_xxx_global.csv** : pour chaque processus, sa date de soumission, sa date de début, sa date de fin et la RAM utilisée.
- **resultats_xxx_allocations.csv** : chaque passage d'un processus sur un processeur (début, fin, processeur).
- **metriques.csv** : une ligne par algorithme. Elle donne le temps d'attente moyen, le temps de réponse moyen, le makespan, l'énergie consommée, l'énergie disponible et le taux d'utilisation.

Les fichiers de sortie sont réécrits à chaque lancement.

## Ajouter un test

1. Créer un dossier `Inputs/Test04` contenant les quatre fichiers d'entrée.
2. Créer un dossier vide `Outputs/Test04`.
3. Ajouter `"Test04"` à la liste `tests` au début de `Code/main.py`.

## Erreurs gérées

Si un fichier d'entrée, un paramètre de `config.txt` ou le dossier de sortie d'un test manque, le programme affiche un message et passe au test suivant au lieu de s'arrêter.

## Tests

Les cas de test (fonctionnement normal et cas d'erreur), avec captures d'écran et justification des résultats, sont dans `Documents_Tests_Python_S3.A.01.pdf`.
