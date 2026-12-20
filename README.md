# SAÉ S3 — Système d'Information e-commerce Pokéd'Aix

**Équipe MOE (groupe 1B4)** — Lucie MACHIAVELLI, Anas OUQUA, Théo SONNEVILLE, Vincent PACORET
**Client (MOA)** — Pokéd'Aix SAS, boutique de cartes à collectionner à Aix-en-Provence

Le projet comprend deux modules qui partagent la même base de données :
- **Site web** (PHP 8, PDO) : site client + console d'administration ;
- **Base de données** (SQL) : schéma, contraintes, procédures stockées et triggers.

Suivi du projet : [Backlog produit](BackLog%20Produit.csv) - [Milestones](https://github.com/WhoIsLu/saes3-pokedaix/milestones?state=all) - [Issues](https://github.com/WhoIsLu/saes3-pokedaix/issues) - [Project Board](https://github.com/users/WhoIsLu/projects/6)

## Sommaire
1. [Présentation de l'équipe](#présentation-de-léquipe)
2. [Planning des sprints](#planning-des-sprints)
3. [Répartition des tâches et état d'avancement](#répartition-des-tâches-et-état-davancement)
4. [Planning de télétravail](#planning-de-télétravail)
5. [Tests](#tests)
6. [Arborescence du dépôt](#arborescence-du-dépôt)
7. [Livrables et jalons officiels](#livrables-et-jalons-officiels)
8. [Bilan individuel par sprint](#bilan-individuel-par-sprint)

---

## Présentation de l'équipe

Les rôles Scrum changent à chaque sprint.

| Membre | Sprint 0 (sem. 45-46) | Sprint 1 (sem. 47-48) | Sprint 2 (sem. 49-50) |
| :--- | :--- | :--- | :--- |
| Lucie MACHIAVELLI | Scrum Master | Développeuse | Développeuse |
| Théo SONNEVILLE | Product Owner | Scrum Master | Développeur |
| Anas OUQUA | Développeur | Product Owner | Product Owner |
| Vincent PACORET | Développeur | Développeur | Scrum Master |

---

## Planning des sprints

| Sprint | Dates | Objectif | Milestone GitHub | État |
| :--- | :--- | :--- | :--- | :--- |
| Sprint 0 | 03/11 → 15/11 | Dépôt Git et Project Board, backlog produit, conception (UC, classes métier, DSS) | [Sprint 0](https://github.com/WhoIsLu/saes3-pokedaix/milestone/1?closed=1) | Terminé |
| Sprint 1 | 16/11 → 29/11 | Conception de la BD (diagramme de classes, schéma relationnel, dictionnaire de données), charte graphique, schéma d'enchaînement des pages | [Sprint 1](https://github.com/WhoIsLu/saes3-pokedaix/milestone/2?closed=1) | Terminé |
| Sprint 2 | 30/11 → 13/12 | Script BD + jeu d'essai, procédures et triggers, inscription, connexion, sessions et droits, adresses, panier, catalogue | [Sprint 2](https://github.com/WhoIsLu/saes3-pokedaix/milestone/3) | En cours de clôture |
| Sprint 3 | 14/12 → 10/01 | Commande, paiement, avis, cahier de recette | [Sprint 3](https://github.com/WhoIsLu/saes3-pokedaix/milestone/4) | À planifier |
| Recette | 11/01 → 14/01 | Tests et corrections | — | — |

Le suivi détaillé se fait dans le [Project Board](https://github.com/users/WhoIsLu/projects/6).

---

## Répartition des tâches et état d'avancement

### Sprint 0 (03/11 → 15/11) : mise en place et conception

| Tâche | Responsable | État | Livrable |
| :--- | :--- | :--- | :--- |
| Dépôt GitHub, Project Board, milestones et labels | Lucie | Terminé | — |
| Rédaction du backlog produit | Théo | Terminé | [BackLog Produit.csv](BackLog%20Produit.csv) |
| Création des issues des US et découpage en tâches | Équipe | Terminé | [Issues](https://github.com/WhoIsLu/saes3-pokedaix/issues?q=label%3Auser-story) |
| Diagrammes de cas d'utilisation | Vincent | Terminé | [docs/diagrammes/use case](docs/diagrammes/use%20case/) |
| Diagramme de classes métier | Vincent | Terminé | [diagramme_classe_metier.png](docs/diagrammes/classes/diagramme_classe_metier.png) |
| Diagrammes de séquence système | Vincent | Terminé | [docs/diagrammes/sequences](docs/diagrammes/sequences/) |
| Poker de complexité et validation du backlog par la MOA | Équipe | Terminé | — |

### Sprint 1 (16/11 → 29/11) : conception BD et site

| Tâche | Responsable | État | Livrable |
| :--- | :--- | :--- | :--- |
| Charte graphique (`index.php` + includes) | Théo | Terminé | [Compte rendu conception web](site/CompteRendu/Compte_Rendu_Conception_Web_S3.A.01%20%282%29.pdf) |
| Schéma d'enchaînement des pages + diagramme d'état de la commande | Vincent | Terminé | [Compte rendu conception web](site/CompteRendu/Compte_Rendu_Conception_Web_S3.A.01%20%282%29.pdf) |
| BD : diagramme de classes | Lucie | Terminé | [Compte rendu création BD](bd/CompteRendu/Compte_Rendu_Creation_BD_S3.A.01.pdf) |
| BD : schéma relationnel | Lucie | Terminé | [Compte rendu création BD](bd/CompteRendu/Compte_Rendu_Creation_BD_S3.A.01.pdf) |
| BD : dictionnaire de données | Lucie | Terminé | [Compte rendu création BD](bd/CompteRendu/Compte_Rendu_Creation_BD_S3.A.01.pdf) |

### Sprint 2 (30/11 → 13/12) : BD et premières pages du site

**Base de données**

| Tâche | Responsable | État  | Livrable |
| :--- | :--- | :--- | :--- |
| Script de création (tables, clés, contraintes) | Anas | Terminé | [CreaBD.sql](bd/CreaBD.sql) - [trace](bd/trace_creation.txt) |
| Jeu d'essai, insertions et requêtes de sélection | Théo | Terminé | [insertions.sql](bd/insertions.sql) - [selections.sql](bd/selections.sql) - [trace insertions](bd/trace_insertions.txt) - [trace sélections](bd/trace_selections.txt) |
| Procédure stockée n°1 + trigger de contrainte | Anas | Terminé | [procedures_triggers.sql](bd/procedures_triggers.sql) |
| Procédure stockée n°2 + trigger de mise à jour | Lucie | Terminé | [procedures_triggers.sql](bd/procedures_triggers.sql) |
| Regroupement des traces et dépôt du livrable procédures/triggers | Théo | Terminé | [Compte rendu procédures et triggers](bd/CompteRendu/Compte_Rendu_BD_Trigger-Procedures_S3.A.01%20%281%29.pdf) - [tests](bd/tests_procedure_triggers.sql) - [trace des tests](bd/trace_tests_procedure_trigger.txt) |

**Site web**

| User story / tâche | Responsable | État | Livrable |
| :--- | :--- | :--- | :--- |
| US09 Créer un compte | Anas | Terminé | [inscription.php](site/inscription.php) |
| US10 Se connecter et se déconnecter | Vincent | Terminé | [connexion.php](site/connexion.php) - [deconnexion.php](site/deconnexion.php) |
| Sessions, cookies et droits selon le rôle | Vincent | Terminé | [auth.php](site/include/auth.php) - [Compte rendu inscription/connexion](site/CompteRendu/Compte_Rendu_InscriptionConnection_Web_S3.A.01.pdf) |
| US11 Gérer mes adresses de livraison | Vincent | En cours (`adresses.php` absent du dépôt alors que [compte.php](site/compte.php) y renvoie) | — |
| US01 Parcourir les catégories | Lucie | Terminé | [produits.php](site/produits.php) - [Compte rendu US prioritaires](site/CompteRendu/Compte_Rendu_USPrioritaires_Web_S3.A.01.pdf) |
| US02 Rechercher un produit par mot-clé | Lucie | Terminé | [recherche.php](site/recherche.php) - [Compte rendu US prioritaires](site/CompteRendu/Compte_Rendu_USPrioritaires_Web_S3.A.01.pdf) |
| US06 Consulter la fiche d'un produit | Théo | Terminé | [ficheProduit.php](site/ficheProduit.php) - [Compte rendu US prioritaires](site/CompteRendu/Compte_Rendu_USPrioritaires_Web_S3.A.01.pdf) |
| US07 Voir qu'un produit est en rupture | Théo | En cours (stock affiché ; badge « Rupture », bouton désactivé et « Me prévenir » à faire) | [ficheProduit.php](site/ficheProduit.php) - [Compte rendu US prioritaires](site/CompteRendu/Compte_Rendu_USPrioritaires_Web_S3.A.01.pdf) |
| US16 Ajouter au panier avec la déclinaison | Anas | Terminé | [formAjoutPanier.php](site/include/formAjoutPanier.php) - [ajoutPanier.php](site/ajoutPanier.php) |
| US17 Modifier les quantités du panier | Anas | Terminé | [panier.php](site/panier.php) |
| Captures des traces et dépôt du livrable PHP | Théo | Terminé | [Compte rendu US prioritaires](site/CompteRendu/Compte_Rendu_USPrioritaires_Web_S3.A.01.pdf) |

**Gestion de projet**

| Tâche | Responsable | État |
| :--- | :--- | :--- |
| ODJ de la sprint review, CR de réunion et analyse du sprint 2 | Théo | Terminé |
| Release `v0.2` et bilan du sprint dans le README | Vincent | À faire |

### Sprint 3 (14/12 → 10/01)

*À planifier lors du sprint planning : US non terminées du sprint 2, puis commande, paiement et avis.*

---

## Planning de télétravail

Créneaux de travail en autonomie sur la SAÉ, par semaine (jour, date et horaires).

| Semaine | Lundi | Mardi | Mercredi | Jeudi | Vendredi | Total |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| S46 (09/11 → 13/11) | **09/11** 08h00 – 12h30 | — | — | — | — | 4h30 |
| S47 (16/11 → 20/11) | — | **17/11** 14h15 – 17h10 | — | **19/11** 09h30 – 12h30 | **20/11** 14h15 – 15h40 | 7h30 |
| S48 (23/11 → 27/11) | — | — | — | — | **27/11** 08h00 – 12h30 | 4h30 |
| S49 (30/11 → 04/12) | **30/11** 14h15 – 17h10 | — | **02/12** 14h15 – 17h10 | — | **04/12** 08h00 – 12h30 | 10h30 |
| S50 (07/12 → 11/12) | — | **08/12** 8h - 12h30 14h15 – 15h40 | **09/12** 08h00 – 12h30 | — | — | 9h |
| S51 (14/12 → 18/12) | *à compléter* | | | | | |
| S01 (04/01 → 08/01) | *à compléter* | | | | | |
| S02 (11/01 → 15/01) | *à compléter* | | | | | |

---

## Tests

| Module | Tests | Traces / documents |
| :--- | :--- | :--- |
| Base de données | Création, insertions, sélections | [trace_creation.txt](bd/trace_creation.txt) - [trace_insertions.txt](bd/trace_insertions.txt) - [trace_selections.txt](bd/trace_selections.txt) |
| Base de données | Procédures stockées et triggers | [tests_procedure_triggers.sql](bd/tests_procedure_triggers.sql) - [trace_tests_procedure_trigger.txt](bd/trace_tests_procedure_trigger.txt) |
| Site web | Inscription, connexion, sessions et droits | [Compte rendu inscription/connexion](site/CompteRendu/Compte_Rendu_InscriptionConnection_Web_S3.A.01.pdf) |
| Site web | US prioritaires (US01, US02, US06, US07, US16, US17) | [Compte rendu US prioritaires](site/CompteRendu/Compte_Rendu_USPrioritaires_Web_S3.A.01.pdf) |
| Python / Java | Tests de la partie ordonnancement | [Documents_Tests_Python_S3.A.01.pdf](docs/sprint2/Documents_Tests_Python_S3.A.01.pdf) |
| Recette | Cahier de recette | En cours, à déposer pour la livraison finale |

---

## Arborescence du dépôt

```
saes3-pokedaix/
├── BackLog Produit.csv        Backlog produit
├── README.md
├── bd/                        Base de données (MariaDB)
│   ├── CreaBD.sql, pokedaix_creation.sql
│   ├── insertions.sql, selections.sql
│   ├── procedures_triggers.sql, tests_procedure_triggers.sql
│   ├── trace_*.txt            Traces d'exécution
│   └── CompteRendu/           CR création BD, CR procédures et triggers
├── docs/
│   ├── diagrammes/            Cas d'utilisation, classes métier, séquences, navigation
│   └── sprint2/               CR web n°2, CR création BD, documentation technique, tests Python
├── maquettes/
├── site/                      Site web PHP 8 / PDO
│   ├── index.php, produits.php, recherche.php, ficheProduit.php
│   ├── inscription.php, connexion.php, deconnexion.php, compte.php
│   ├── panier.php, ajoutPanier.php
│   ├── include/               auth, connexion PDO, head, header, menu, footer, panier
│   ├── css/, images/, Capture-ecran/
│   └── CompteRendu/           CR conception web, CR inscription/connexion, CR US prioritaires
└── Projet/                    Partie Java (JavaFX) : ordonnancement
```

---

## Livrables et jalons officiels

| Date | Livrable | Lien |
| :--- | :--- | :--- |
| 13/11/2026 | Backlog produit et planning des sprints | [BackLog Produit.csv](BackLog%20Produit.csv) |
| 29/11/2026 | BD : diagramme de classes, dictionnaire de données, schéma relationnel | [Compte rendu création BD](bd/CompteRendu/Compte_Rendu_Creation_BD_S3.A.01.pdf) |
| 29/11/2026 | PHP : charte graphique et schéma d'enchaînement des pages | [Compte rendu conception web](site/CompteRendu/Compte_Rendu_Conception_Web_S3.A.01%20%282%29.pdf) |
| 06/12/2026 | BD : script de création + insertions | [CreaBD.sql](bd/CreaBD.sql) - [insertions.sql](bd/insertions.sql) - [selections.sql](bd/selections.sql) |
| 06/12/2026 | PHP : authentification, sessions, mots de passe chiffrés | [Compte rendu inscription/connexion](site/CompteRendu/Compte_Rendu_InscriptionConnection_Web_S3.A.01.pdf) |
| 13/12/2026 | BD : procédures stockées et triggers | [Compte rendu procédures et triggers](bd/CompteRendu/Compte_Rendu_BD_Trigger-Procedures_S3.A.01%20%281%29.pdf) |
| 16/12/2026 | PHP : pages des US prioritaires (catalogue, recherche, fiche produit, panier), dépôt sur WebEtude | [Compte rendu US prioritaires](site/CompteRendu/Compte_Rendu_USPrioritaires_Web_S3.A.01.pdf) |
| 23/12/2026 | PHP: Cahier de Recette+Appel procédures+ Autres users story | - |
| 15/01/2027 | Livraison finale (site + BD, cahier de recette, documentations) | - |

---

## Bilan individuel par sprint

Chaque membre complète sa ligne à la fin du sprint.

### Sprint 0 (03/11 → 15/11) : mise en place et conception

| Membre | Travail réalisé |
| :--- | :--- |
| Lucie | Dépôt GitHub, Project Board, milestones et labels ; issues US01 à US08 et leurs tâches |
| Anas OUQUA | Issues US16 à US22, US24, US27 à US31 et leurs tâches | 
| Théo | Backlog produit ; issues US09 à US15, US23, US25, US26 et leurs tâches ; poker de complexité |
| Vincent | Issues US32 à US35 ; cas d'utilisation, diagramme de classes métier, diagrammes de séquence système |

### Sprint 1 (16/11 → 29/11) : conception BD et site

| Membre | Travail réalisé |
| :--- | :--- |
| Lucie | Diagramme de classes, schéma relationnel et dictionnaire de données |
| Anas OUQUA | Partie java |
| Théo | Charte graphique (index.php, includes, CSS) |
| Vincent | Schéma d'enchaînement des pages et diagramme d'état de la commande |

### Sprint 2 (30/11 → 13/12) : BD et premières pages du site

| Membre | Travail réalisé |
| :--- | :--- |
| Lucie | Procédure stockée n°2 et trigger de mise à jour, US01 et US02 |
| Anas OUQUA | Script de création de la BD ; US09 création de compte ; procédure n°1 et trigger de contrainte, US16 et US17 |
| Théo | Jeu d'essai, insertions et requêtes ; dépôt du livrable procédures/triggers ; ODJ, CR et analyse du sprint ; US06 et US07 |
| Vincent | US10 connexion/déconnexion ; sessions, cookies et droits selon le rôle ; US11 adresses ; dépôt du livrable authentification ; milestones GitHub |

## Évaluation des sprints SAÉ (cf. EP)

![](https://docs.google.com/spreadsheets/d/e/2PACX-1vTc3HJJ9iSI4aa2I9a567wX1AUEmgGrQsPl7tHGSAJ_Z-lzWXwYhlhcVIhh5vCJxoxHXYKjSLetP6NS/pubchart?oid=1097914647&format=image)
