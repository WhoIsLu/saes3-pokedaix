# SAÉ S3 — Système d'Information e-commerce Pokéd'Aix

**Équipe MOE (groupe 1B4)** — Lucie MACHIAVELLI, Anas OUQUA, Théo SONNEVILLE, Vincent PACORET
**Client (MOA)** — Pokéd'Aix SAS, boutique de cartes à collectionner à Aix-en-Provence

Le projet comprend deux modules qui partagent la même base de données :
- **Site web** (PHP 8, PDO) : site client + console d'administration ;
- **Base de données** (SQL) : schéma, contraintes, procédures stockées et triggers.

Suivi du projet : [Backlog produit](BackLog%20Produit.csv) · [Milestones](https://github.com/WhoIsLu/saes3-pokedaix/milestones?state=all) · [Issues](https://github.com/WhoIsLu/saes3-pokedaix/issues) · [Project Board](https://github.com/users/WhoIsLu/projects/6)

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

| Membre | GitHub | Sprint 0 (sem. 45-46) | Sprint 1 (sem. 47-48) | Sprint 2 (sem. 49-50) |
| :--- | :--- | :--- | :--- | :--- |
| Lucie MACHIAVELLI | [@WhoIsLu](https://github.com/WhoIsLu) | Scrum Master | Développeuse | *à compléter* |
| Théo SONNEVILLE | [@theosonneville](https://github.com/theosonneville) | Product Owner | Scrum Master | *à compléter* |
| Anas OUQUA | [@anasouqua26](https://github.com/anasouqua26) | Développeur | Product Owner | *à compléter* |
| Vincent PACORET | [@pepito-arc](https://github.com/pepito-arc) | Développeur | Développeur | *à compléter* |

---

## Planning des sprints

| Sprint | Dates | Objectif | Milestone GitHub | État |
| :--- | :--- | :--- | :--- | :--- |
| Sprint 0 | 03/11 → 15/11 | Dépôt Git et Project Board, backlog produit, conception (UC, classes métier, DSS) | [Sprint 0](https://github.com/WhoIsLu/saes3-pokedaix/milestone/1?closed=1) | Terminé |
| Sprint 1 | 16/11 → 29/11 | Conception de la BD (diagramme de classes, schéma relationnel, dictionnaire de données), charte graphique, schéma d'enchaînement des pages | [Sprint 1](https://github.com/WhoIsLu/saes3-pokedaix/milestone/2?closed=1) | Terminé |
| Sprint 2 | 30/11 → 13/12 | Script BD + jeu d'essai, procédures et triggers, inscription, connexion, sessions et droits, adresses, panier, catalogue | [Sprint 2](https://github.com/WhoIsLu/saes3-pokedaix/milestone/3) | En cours de clôture |
| Sprint 3 | 14/12 → 10/01 | Commande, paiement, avis, cahier de recette | [Sprint 3](https://github.com/WhoIsLu/saes3-pokedaix/milestone/4) | À planifier |
| Recette | 11/01 → 14/01 | Tests et corrections | — | — |

Le suivi détaillé se fait dans le [Project Board](https://github.com/users/WhoIsLu/projects/6) : une issue par user story (US), découpée en tâches BD / IHM / Dev / Tests. Colonnes : *Backlog produit* → *US du sprint* → *À faire* → *En cours* → *Terminée*.

---

## Répartition des tâches et état d'avancement

### Sprint 0 (03/11 → 15/11) : mise en place et conception

| Tâche | Responsable | État | Issue | Livrable |
| :--- | :--- | :--- | :--- | :--- |
| Dépôt GitHub, Project Board, milestones et labels | Lucie | Terminé | [#198](https://github.com/WhoIsLu/saes3-pokedaix/issues/198) | — |
| Rédaction du backlog produit | Théo | Terminé | [#199](https://github.com/WhoIsLu/saes3-pokedaix/issues/199) | [BackLog Produit.csv](BackLog%20Produit.csv) |
| Création des issues des US et découpage en tâches | Équipe | Terminé | [#200](https://github.com/WhoIsLu/saes3-pokedaix/issues/200) | [Issues](https://github.com/WhoIsLu/saes3-pokedaix/issues?q=label%3Auser-story) |
| Diagrammes de cas d'utilisation | Vincent | Terminé | [#201](https://github.com/WhoIsLu/saes3-pokedaix/issues/201) | [docs/diagrammes/use case](docs/diagrammes/use%20case/) |
| Diagramme de classes métier | Vincent | Terminé | [#202](https://github.com/WhoIsLu/saes3-pokedaix/issues/202) | [diagramme_classe_metier.png](docs/diagrammes/classes/diagramme_classe_metier.png) |
| Diagrammes de séquence système | Vincent | Terminé | [#203](https://github.com/WhoIsLu/saes3-pokedaix/issues/203) | [docs/diagrammes/sequences](docs/diagrammes/sequences/) |
| Poker de complexité et validation du backlog par la MOA | Équipe | Terminé | [#204](https://github.com/WhoIsLu/saes3-pokedaix/issues/204) | — |

### Sprint 1 (16/11 → 29/11) : conception BD et site

| Tâche | Responsable | État | Issue | Livrable |
| :--- | :--- | :--- | :--- | :--- |
| Charte graphique (`index.php` + includes) | Théo | Terminé | [#205](https://github.com/WhoIsLu/saes3-pokedaix/issues/205) | [Compte rendu conception web](site/CompteRendu/Compte_Rendu_Conception_Web_S3.A.01%20%282%29.pdf) · [capture](site/Capture-ecran/Charte-Graphique.png) |
| Schéma d'enchaînement des pages + diagramme d'état de la commande | Vincent | Terminé | [#206](https://github.com/WhoIsLu/saes3-pokedaix/issues/206) | [Compte rendu conception web](site/CompteRendu/Compte_Rendu_Conception_Web_S3.A.01%20%282%29.pdf) · [diagramme de navigation](docs/diagrammes/navigation/diagramme_de_navigation.drawio.png) |
| BD : diagramme de classes | Lucie | Terminé | [#207](https://github.com/WhoIsLu/saes3-pokedaix/issues/207) | [Compte rendu création BD](bd/CompteRendu/Compte_Rendu_Creation_BD_S3.A.01.pdf) |
| BD : schéma relationnel | Lucie | Terminé | [#208](https://github.com/WhoIsLu/saes3-pokedaix/issues/208) | [Compte rendu création BD](bd/CompteRendu/Compte_Rendu_Creation_BD_S3.A.01.pdf) |
| BD : dictionnaire de données | Lucie | Terminé | [#209](https://github.com/WhoIsLu/saes3-pokedaix/issues/209) | [Compte rendu création BD](bd/CompteRendu/Compte_Rendu_Creation_BD_S3.A.01.pdf) |

### Sprint 2 (30/11 → 13/12) : BD et premières pages du site

**Base de données**

| Tâche | Responsable | État | Issue | Livrable |
| :--- | :--- | :--- | :--- | :--- |
| Script de création (tables, clés, contraintes) | Anas | Terminé | [#210](https://github.com/WhoIsLu/saes3-pokedaix/issues/210) | [CreaBD.sql](bd/CreaBD.sql) · [trace](bd/trace_creation.txt) |
| Jeu d'essai, insertions et requêtes de sélection | Théo | Terminé | [#211](https://github.com/WhoIsLu/saes3-pokedaix/issues/211) | [insertions.sql](bd/insertions.sql) · [selections.sql](bd/selections.sql) · [traces](bd/trace_insertions.txt) |
| Procédure stockée n°1 + trigger de contrainte | Anas | À faire | [#213](https://github.com/WhoIsLu/saes3-pokedaix/issues/213) | [procedures_triggers.sql](bd/procedures_triggers.sql) |
| Procédure stockée n°2 + trigger de mise à jour | Lucie | À faire | [#214](https://github.com/WhoIsLu/saes3-pokedaix/issues/214) | [procedures_triggers.sql](bd/procedures_triggers.sql) |
| Regroupement des traces et dépôt du livrable procédures/triggers | Théo | Terminé | [#215](https://github.com/WhoIsLu/saes3-pokedaix/issues/215) | [Compte rendu procédures et triggers](bd/CompteRendu/Compte_Rendu_BD_Trigger-Procedures_S3.A.01%20%281%29.pdf) · [tests](bd/tests_procedure_triggers.sql) |

**Site web**

| User story / tâche | Responsable | État | Issue | Livrable |
| :--- | :--- | :--- | :--- | :--- |
| US09 Créer un compte | Anas | Terminé | [#7](https://github.com/WhoIsLu/saes3-pokedaix/issues/7) | [inscription.php](site/inscription.php) |
| US10 Se connecter et se déconnecter | Vincent | Terminé | [#8](https://github.com/WhoIsLu/saes3-pokedaix/issues/8) | [connexion.php](site/connexion.php) · [deconnexion.php](site/deconnexion.php) |
| Sessions, cookies et droits selon le rôle | Vincent | Terminé | [#212](https://github.com/WhoIsLu/saes3-pokedaix/issues/212) | [auth.php](site/include/auth.php) · [Compte rendu inscription/connexion](site/CompteRendu/Compte_Rendu_InscriptionConnection_Web_S3.A.01.pdf) |
| US11 Gérer mes adresses de livraison | Vincent | Terminé | [#9](https://github.com/WhoIsLu/saes3-pokedaix/issues/9) | — |
| US01 Parcourir les catégories | Lucie | À faire | [#2](https://github.com/WhoIsLu/saes3-pokedaix/issues/2) | — |
| US02 Rechercher un produit par mot-clé | Lucie | À faire | [#10](https://github.com/WhoIsLu/saes3-pokedaix/issues/10) | — |
| US06 Consulter la fiche d'un produit | Théo | À faire | [#14](https://github.com/WhoIsLu/saes3-pokedaix/issues/14) | [ficheProduit.php](site/ficheProduit.php) |
| US07 Voir qu'un produit est en rupture | Théo | À faire | [#15](https://github.com/WhoIsLu/saes3-pokedaix/issues/15) | — |
| US16 Ajouter au panier avec la déclinaison | Anas | À faire | [#52](https://github.com/WhoIsLu/saes3-pokedaix/issues/52) | — |
| US17 Modifier les quantités du panier | Anas | À faire | [#72](https://github.com/WhoIsLu/saes3-pokedaix/issues/72) | — |
| Captures des traces et dépôt du livrable PHP | Théo | À faire | [#216](https://github.com/WhoIsLu/saes3-pokedaix/issues/216) | — |

**Gestion de projet**

| Tâche | Responsable | État | Issue |
| :--- | :--- | :--- | :--- |
| ODJ de la sprint review, CR de réunion et analyse du sprint 2 | Théo | Terminé | [#217](https://github.com/WhoIsLu/saes3-pokedaix/issues/217) |
| Release `v0.2` et bilan du sprint dans le README | Vincent | En cours | [#218](https://github.com/WhoIsLu/saes3-pokedaix/issues/218) |

### Sprint 3 (14/12 → 10/01)

*À planifier lors du sprint planning : US non terminées du sprint 2, puis commande, paiement et avis.*

---

## Planning de télétravail

Créneaux de travail en autonomie sur la SAÉ, par semaine (jour, date et horaires).

| Semaine | Lundi | Mardi | Mercredi | Jeudi | Vendredi | Total |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| S46 (09/11 → 13/11) | **09/11** 08h00 – 12h30 | — | — | — | — | 4h30 |
| S47 (16/11 → 20/11) | — | **17/11** 14h15 – 17h10 | — | **19/11** 09h30 – 12h30 | **20/11** 14h15 – 15h40 | 7h20 |
| S48 (23/11 → 27/11) | — | — | — | — | **27/11** 08h00 – 12h30 | 4h30 |
| S49 (30/11 → 04/12) | **30/11** 14h15 – 17h10 | — | **02/12** 14h15 – 17h10 | — | **04/12** 08h00 – 12h30 | 10h20 |
| S50 (07/12 → 11/12) | — | **08/12** 14h15 – 15h40 | **09/12** 08h00 – 12h30 | — | — | 5h55 |
| S51 (14/12 → 18/12) | *à compléter* | | | | | |
| S01 (04/01 → 08/01) | *à compléter* | | | | | |
| S02 (11/01 → 15/01) | *à compléter* | | | | | |

**Présence de chaque membre**

| Date | Horaires | Anas | Vincent | Théo | Lucie |
| :--- | :--- | :---: | :---: | :---: | :---: |
| Lun. 09/11 | 08h00 – 12h30 | ✅ | ✅ | ✅ | ✅ |
| Mar. 17/11 | 14h15 – 17h10 | ✅ | ✅ | ✅ | ✅ |
| Jeu. 19/11 | 09h30 – 12h30 | ✅ | ✅ | ✅ | ✅ |
| Ven. 20/11 | 14h15 – 15h40 | ✅ | ✅ | ✅ | ✅ |
| Ven. 27/11 | 08h00 – 12h30 | ✅ | ✅ | ✅ | ✅ |
| Lun. 30/11 | 14h15 – 17h10 | ✅ | ✅ | ✅ | ✅ |
| Mer. 02/12 | 14h15 – 17h10 | ❌ | ✅ | ✅ | ✅ |
| Ven. 04/12 | 08h00 – 12h30 | ❌ | ❌ | ✅ | ✅ |
| Mar. 08/12 | 14h15 – 15h40 | ✅ | ✅ | ✅ | ✅ |
| Mer. 09/12 | 08h00 – 12h30 | ✅ | ✅ | ✅ | ✅ |

---

## Tests

### Base de données
- **Création** : [CreaBD.sql](bd/CreaBD.sql), trace d'exécution [trace_creation.txt](bd/trace_creation.txt).
- **Jeu d'essai et requêtes** : [insertions.sql](bd/insertions.sql) et [selections.sql](bd/selections.sql), traces [trace_insertions.txt](bd/trace_insertions.txt) et [trace_selections.txt](bd/trace_selections.txt).
- **Procédures stockées et triggers** : [procedures_triggers.sql](bd/procedures_triggers.sql), tests (un cas accepté, un cas refusé) dans [tests_procedure_triggers.sql](bd/tests_procedure_triggers.sql), traces dans le [compte rendu](bd/CompteRendu/Compte_Rendu_BD_Trigger-Procedures_S3.A.01%20%281%29.pdf).

### Site web
- **Inscription, connexion, déconnexion, sessions et droits** : traces d'exécution dans le [compte rendu inscription/connexion](site/CompteRendu/Compte_Rendu_InscriptionConnection_Web_S3.A.01.pdf) (mot de passe haché en base, message d'erreur générique, blocage après 5 tentatives, accès refusé selon le rôle).
- Chaque user story a une issue *Tests* dédiée (label `tests`) qui décrit les cas à vérifier.
- *Cahier de recette : sprint 3.*

---

## Arborescence du dépôt

```
saes3-pokedaix/
├── bd/                    Base de données
│   ├── CompteRendu/       Comptes rendus (conception BD, procédures et triggers)
│   ├── CreaBD.sql         Script de création
│   ├── insertions.sql     Jeu d'essai
│   ├── selections.sql     Requêtes de consultation
│   ├── procedures_triggers.sql
│   ├── tests_procedure_triggers.sql
│   └── trace_*.txt        Traces d'exécution
├── docs/
│   ├── diagrammes/        Cas d'utilisation, classes métier, séquences, navigation
│   └── sprint2/           Comptes rendus du sprint 2
├── maquettes/             Maquettes du site
├── site/                  Site web PHP
│   ├── CompteRendu/       Comptes rendus (conception web, inscription/connexion)
│   ├── Capture-ecran/     Captures (charte graphique)
│   ├── include/           En-tête, menu, pied de page, connexion PDO, authentification
│   ├── css/  images/
│   └── *.php              Pages (accueil, inscription, connexion, compte, fiche produit…)
├── BackLog Produit.csv    Backlog produit
└── README.md
```

---

## Livrables et jalons officiels

| Date | Livrable | Lien |
| :--- | :--- | :--- |
| 13/11/2026 | Backlog produit et planning des sprints | [BackLog Produit.csv](BackLog%20Produit.csv) |
| 29/11/2026 | BD : diagramme de classes, dictionnaire de données, schéma relationnel | [Compte rendu création BD](bd/CompteRendu/Compte_Rendu_Creation_BD_S3.A.01.pdf) |
| 29/11/2026 | PHP : charte graphique et schéma d'enchaînement des pages | [Compte rendu conception web](site/CompteRendu/Compte_Rendu_Conception_Web_S3.A.01%20%282%29.pdf) |
| 06/12/2026 | BD : script de création + insertions | [CreaBD.sql](bd/CreaBD.sql) · [insertions.sql](bd/insertions.sql) · [selections.sql](bd/selections.sql) |
| 06/12/2026 | PHP : authentification, sessions, mots de passe chiffrés | [Compte rendu inscription/connexion](site/CompteRendu/Compte_Rendu_InscriptionConnection_Web_S3.A.01.pdf) |
| 13/12/2026 | BD : procédures stockées et triggers | [Compte rendu procédures et triggers](bd/CompteRendu/Compte_Rendu_BD_Trigger-Procedures_S3.A.01%20%281%29.pdf) |
| 13/12/2026 | Fin du sprint 2 | Release `v0.2` *(à publier)* |
| 08/01/2027 | Fin du sprint 3 | Release `v0.3` |
| 15/01/2027 | Livraison finale (site + BD, cahier de recette, documentations) | Release `v1.0` |

---

## Bilan individuel par sprint

Chaque membre complète sa ligne à la fin du sprint. Le détail est visible dans les commits et les issues GitHub.

### Sprint 0 (03/11 → 15/11) : mise en place et conception

| Membre | Travail réalisé | Issues |
| :--- | :--- | :--- |
| Lucie | Dépôt GitHub, Project Board, milestones et labels ; issues US01 à US08 et leurs tâches | [#198](https://github.com/WhoIsLu/saes3-pokedaix/issues/198), [#200](https://github.com/WhoIsLu/saes3-pokedaix/issues/200) |
| Anas OUQUA | Issues US16 à US22, US24, US27 à US31 et leurs tâches | [#200](https://github.com/WhoIsLu/saes3-pokedaix/issues/200) |
| Théo | Backlog produit ; issues US09 à US15, US23, US25, US26 et leurs tâches ; poker de complexité | [#199](https://github.com/WhoIsLu/saes3-pokedaix/issues/199), [#200](https://github.com/WhoIsLu/saes3-pokedaix/issues/200), [#204](https://github.com/WhoIsLu/saes3-pokedaix/issues/204) |
| Vincent | Issues US32 à US35 ; cas d'utilisation, diagramme de classes métier, diagrammes de séquence système | [#201](https://github.com/WhoIsLu/saes3-pokedaix/issues/201), [#202](https://github.com/WhoIsLu/saes3-pokedaix/issues/202), [#203](https://github.com/WhoIsLu/saes3-pokedaix/issues/203) |

### Sprint 1 (16/11 → 29/11) : conception BD et site

| Membre | Travail réalisé | Issues |
| :--- | :--- | :--- |
| Lucie | Diagramme de classes, schéma relationnel et dictionnaire de données | [#207](https://github.com/WhoIsLu/saes3-pokedaix/issues/207), [#208](https://github.com/WhoIsLu/saes3-pokedaix/issues/208), [#209](https://github.com/WhoIsLu/saes3-pokedaix/issues/209) |
| Anas OUQUA | *à compléter* | |
| Théo | Charte graphique (`index.php`, includes, CSS) | [#205](https://github.com/WhoIsLu/saes3-pokedaix/issues/205) |
| Vincent | Schéma d'enchaînement des pages et diagramme d'état de la commande | [#206](https://github.com/WhoIsLu/saes3-pokedaix/issues/206) |

### Sprint 2 (30/11 → 13/12) : BD et premières pages du site

| Membre | Travail réalisé | Issues |
| :--- | :--- | :--- |
| Lucie | Procédure stockée n°2 et trigger de mise à jour, US01 et US02 (à faire) | [#214](https://github.com/WhoIsLu/saes3-pokedaix/issues/214), [#2](https://github.com/WhoIsLu/saes3-pokedaix/issues/2), [#10](https://github.com/WhoIsLu/saes3-pokedaix/issues/10) |
| Anas OUQUA | Script de création de la BD ; US09 création de compte ; procédure n°1 et trigger de contrainte, US16 et US17 (à faire) | [#210](https://github.com/WhoIsLu/saes3-pokedaix/issues/210), [#7](https://github.com/WhoIsLu/saes3-pokedaix/issues/7), [#213](https://github.com/WhoIsLu/saes3-pokedaix/issues/213), [#52](https://github.com/WhoIsLu/saes3-pokedaix/issues/52), [#72](https://github.com/WhoIsLu/saes3-pokedaix/issues/72) |
| Théo | Jeu d'essai, insertions et requêtes ; dépôt du livrable procédures/triggers ; ODJ, CR et analyse du sprint ; US06 et US07 (à faire) | [#211](https://github.com/WhoIsLu/saes3-pokedaix/issues/211), [#215](https://github.com/WhoIsLu/saes3-pokedaix/issues/215), [#217](https://github.com/WhoIsLu/saes3-pokedaix/issues/217), [#14](https://github.com/WhoIsLu/saes3-pokedaix/issues/14), [#15](https://github.com/WhoIsLu/saes3-pokedaix/issues/15) |
| Vincent | US10 connexion/déconnexion ; sessions, cookies et droits selon le rôle ; US11 adresses ; dépôt du livrable authentification ; milestones GitHub | [#8](https://github.com/WhoIsLu/saes3-pokedaix/issues/8), [#212](https://github.com/WhoIsLu/saes3-pokedaix/issues/212), [#9](https://github.com/WhoIsLu/saes3-pokedaix/issues/9), [#218](https://github.com/WhoIsLu/saes3-pokedaix/issues/218) |

## Évaluation des sprints SAÉ (cf. EP)

![](https://docs.google.com/spreadsheets/d/e/2PACX-1vTc3HJJ9iSI4aa2I9a567wX1AUEmgGrQsPl7tHGSAJ_Z-lzWXwYhlhcVIhh5vCJxoxHXYKjSLetP6NS/pubchart?oid=1097914647&format=image)
