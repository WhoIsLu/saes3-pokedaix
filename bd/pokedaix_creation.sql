-- =====================================================================
-- Pokéd'Aix - Script de création de la base de données
-- SAE S3.01 - Groupe 1B4
-- =====================================================================

-- Suppression des tables (ordre inverse de la création)
DROP TABLE IF EXISTS VenteBoutique;
DROP TABLE IF EXISTS Inventaire;
DROP TABLE IF EXISTS Reception;
DROP TABLE IF EXISTS Fournisseur;
DROP TABLE IF EXISTS Employe;
DROP TABLE IF EXISTS PhotoAvis;
DROP TABLE IF EXISTS Avis;
DROP TABLE IF EXISTS Reglement;
DROP TABLE IF EXISTS LigneCommande;
DROP TABLE IF EXISTS Commande;
DROP TABLE IF EXISTS ModeLivraison;
DROP TABLE IF EXISTS Favoris;
DROP TABLE IF EXISTS CarteBancaire;
DROP TABLE IF EXISTS Adresse;
DROP TABLE IF EXISTS Client;
DROP TABLE IF EXISTS Composer;
DROP TABLE IF EXISTS Apparenter;
DROP TABLE IF EXISTS Regrouper;
DROP TABLE IF EXISTS Photo;
DROP TABLE IF EXISTS Declinaison;
DROP TABLE IF EXISTS ProduitDerive;
DROP TABLE IF EXISTS Carte;
DROP TABLE IF EXISTS Produit;
DROP TABLE IF EXISTS Regroupement;
DROP TABLE IF EXISTS Categorie;
DROP TABLE IF EXISTS Marque;
DROP TABLE IF EXISTS Licence;


-- =====================================================================
-- 1. Catalogue
-- =====================================================================

CREATE TABLE Licence
(
    idLicence   DECIMAL(5),
    nomLicence  VARCHAR(50) NOT NULL,
    CONSTRAINT pk_licence PRIMARY KEY (idLicence),
    CONSTRAINT uk_licence_nom UNIQUE (nomLicence)
);

CREATE TABLE Marque
(
    idMarque   DECIMAL(5),
    nomMarque  VARCHAR(50) NOT NULL,
    CONSTRAINT pk_marque PRIMARY KEY (idMarque),
    CONSTRAINT uk_marque_nom UNIQUE (nomMarque)
);

CREATE TABLE Categorie
(
    idCategorie        DECIMAL(5),
    nomCategorie       VARCHAR(50) NOT NULL,
    idCategorieParent  DECIMAL(5),
    CONSTRAINT pk_categorie PRIMARY KEY (idCategorie),
    CONSTRAINT fk_categorie_parent FOREIGN KEY (idCategorieParent) REFERENCES Categorie(idCategorie)
);

CREATE TABLE Regroupement
(
    idRegroupement   DECIMAL(5),
    nomRegroupement  VARCHAR(50) NOT NULL,
    CONSTRAINT pk_regroupement PRIMARY KEY (idRegroupement),
    CONSTRAINT uk_regroupement_nom UNIQUE (nomRegroupement)
);

CREATE TABLE Produit
(
    idProduit    DECIMAL(5),
    nomProduit   VARCHAR(100) NOT NULL,
    description  VARCHAR(500),
    extension    VARCHAR(100),
    scelle       BOOLEAN NOT NULL,
    idMarque     DECIMAL(5) NOT NULL,
    idCategorie  DECIMAL(5) NOT NULL,
    idLicence    DECIMAL(5),
    CONSTRAINT pk_produit PRIMARY KEY (idProduit),
    CONSTRAINT fk_produit_marque FOREIGN KEY (idMarque) REFERENCES Marque(idMarque),
    CONSTRAINT fk_produit_categorie FOREIGN KEY (idCategorie) REFERENCES Categorie(idCategorie),
    CONSTRAINT fk_produit_licence FOREIGN KEY (idLicence) REFERENCES Licence(idLicence)
);

CREATE TABLE Carte
(
    idProduit    DECIMAL(5),
    numeroCarte  VARCHAR(20),
    rarete       VARCHAR(20) NOT NULL,
    gradation    VARCHAR(20),
    CONSTRAINT pk_carte PRIMARY KEY (idProduit),
    CONSTRAINT fk_carte_produit FOREIGN KEY (idProduit) REFERENCES Produit(idProduit),
    CONSTRAINT ck_carte_rarete CHECK (rarete IN ('COMMUNE', 'PEU_COMMUNE', 'RARE', 'ULTRA_RARE'))
);

CREATE TABLE ProduitDerive
(
    idProduit   DECIMAL(5),
    matiere     VARCHAR(100),
    dimensions  VARCHAR(50),
    CONSTRAINT pk_produitderive PRIMARY KEY (idProduit),
    CONSTRAINT fk_produitderive_produit FOREIGN KEY (idProduit) REFERENCES Produit(idProduit)
);

CREATE TABLE Declinaison
(
    idDeclinaison  DECIMAL(5),
    prix           DECIMAL(8,2) NOT NULL,
    prixSolde      DECIMAL(8,2),
    stock          DECIMAL(5) NOT NULL,
    stockMin       DECIMAL(5) NOT NULL,
    stockMax       DECIMAL(5) NOT NULL,
    langue         VARCHAR(2),
    etat           VARCHAR(10),
    taille         VARCHAR(10),
    couleur        VARCHAR(30),
    idProduit      DECIMAL(5) NOT NULL,
    CONSTRAINT pk_declinaison PRIMARY KEY (idDeclinaison),
    CONSTRAINT fk_declinaison_produit FOREIGN KEY (idProduit) REFERENCES Produit(idProduit),
    CONSTRAINT ck_declinaison_prix CHECK (prix > 0),
    CONSTRAINT ck_declinaison_prixsolde CHECK (prixSolde < prix),
    CONSTRAINT ck_declinaison_stock CHECK (stock >= 0),
    CONSTRAINT ck_declinaison_stockmin CHECK (stockMin >= 0),
    CONSTRAINT ck_declinaison_stockmax CHECK (stockMax >= stockMin),
    CONSTRAINT ck_declinaison_langue CHECK (langue IN ('FR', 'EN', 'JP')),
    CONSTRAINT ck_declinaison_etat CHECK (etat IN ('MINT', 'NEAR_MINT', 'EXCELLENT', 'GOOD', 'PLAYED'))
);

CREATE TABLE Photo
(
    idPhoto        DECIMAL(5),
    url            VARCHAR(250) NOT NULL,
    idDeclinaison  DECIMAL(5) NOT NULL,
    CONSTRAINT pk_photo PRIMARY KEY (idPhoto),
    CONSTRAINT fk_photo_declinaison FOREIGN KEY (idDeclinaison) REFERENCES Declinaison(idDeclinaison)
);

CREATE TABLE Regrouper
(
    idProduit       DECIMAL(5),
    idRegroupement  DECIMAL(5),
    CONSTRAINT pk_regrouper PRIMARY KEY (idProduit, idRegroupement),
    CONSTRAINT fk_regrouper_produit FOREIGN KEY (idProduit) REFERENCES Produit(idProduit),
    CONSTRAINT fk_regrouper_regroupement FOREIGN KEY (idRegroupement) REFERENCES Regroupement(idRegroupement)
);

CREATE TABLE Apparenter
(
    idProduit           DECIMAL(5),
    idProduitApparente  DECIMAL(5),
    CONSTRAINT pk_apparenter PRIMARY KEY (idProduit, idProduitApparente),
    CONSTRAINT fk_apparenter_produit FOREIGN KEY (idProduit) REFERENCES Produit(idProduit),
    CONSTRAINT fk_apparenter_apparente FOREIGN KEY (idProduitApparente) REFERENCES Produit(idProduit),
    CONSTRAINT ck_apparenter_different CHECK (idProduit <> idProduitApparente)
);

CREATE TABLE Composer
(
    idProduit      DECIMAL(5),
    idDeclinaison  DECIMAL(5),
    quantite       DECIMAL(4) NOT NULL,
    CONSTRAINT pk_composer PRIMARY KEY (idProduit, idDeclinaison),
    CONSTRAINT fk_composer_produit FOREIGN KEY (idProduit) REFERENCES Produit(idProduit),
    CONSTRAINT fk_composer_declinaison FOREIGN KEY (idDeclinaison) REFERENCES Declinaison(idDeclinaison),
    CONSTRAINT ck_composer_quantite CHECK (quantite > 0)
);


-- =====================================================================
-- 2. Clients
-- =====================================================================

CREATE TABLE Client
(
    idClient        DECIMAL(5),
    nom             VARCHAR(50) NOT NULL,
    prenom          VARCHAR(50) NOT NULL,
    email           VARCHAR(100) NOT NULL,
    mdp             VARCHAR(255) NOT NULL,
    tel             CHAR(10),
    pointsFidelite  DECIMAL(6) DEFAULT 0 NOT NULL,
    CONSTRAINT pk_client PRIMARY KEY (idClient),
    CONSTRAINT uk_client_email UNIQUE (email),
    CONSTRAINT ck_client_points CHECK (pointsFidelite >= 0)
);

CREATE TABLE Adresse
(
    idAdresse   DECIMAL(5),
    rue         VARCHAR(100) NOT NULL,
    codePostal  CHAR(5) NOT NULL,
    ville       VARCHAR(50) NOT NULL,
    idClient    DECIMAL(5) NOT NULL,
    CONSTRAINT pk_adresse PRIMARY KEY (idAdresse),
    CONSTRAINT fk_adresse_client FOREIGN KEY (idClient) REFERENCES Client(idClient),
    CONSTRAINT ck_adresse_codepostal CHECK (codePostal REGEXP '^[0-9]{5}$')
);

CREATE TABLE CarteBancaire
(
    idCarte           DECIMAL(5),
    titulaire         VARCHAR(100) NOT NULL,
    derniersChiffres  CHAR(4) NOT NULL,
    dateExp           CHAR(5) NOT NULL,
    idClient          DECIMAL(5) NOT NULL,
    CONSTRAINT pk_cartebancaire PRIMARY KEY (idCarte),
    CONSTRAINT uk_cartebancaire_client UNIQUE (idClient),
    CONSTRAINT fk_cartebancaire_client FOREIGN KEY (idClient) REFERENCES Client(idClient),
    CONSTRAINT ck_cartebancaire_chiffres CHECK (derniersChiffres REGEXP '^[0-9]{4}$'),
    CONSTRAINT ck_cartebancaire_dateexp CHECK (dateExp LIKE '__/__')
);

CREATE TABLE Favoris
(
    idClient   DECIMAL(5),
    idProduit  DECIMAL(5),
    CONSTRAINT pk_favoris PRIMARY KEY (idClient, idProduit),
    CONSTRAINT fk_favoris_client FOREIGN KEY (idClient) REFERENCES Client(idClient),
    CONSTRAINT fk_favoris_produit FOREIGN KEY (idProduit) REFERENCES Produit(idProduit)
);


-- =====================================================================
-- 3. Commandes
-- =====================================================================

CREATE TABLE ModeLivraison
(
    idModeLivraison  DECIMAL(5),
    libelle          VARCHAR(50) NOT NULL,
    tarif            DECIMAL(6,2) NOT NULL,
    CONSTRAINT pk_modelivraison PRIMARY KEY (idModeLivraison),
    CONSTRAINT uk_modelivraison_libelle UNIQUE (libelle),
    CONSTRAINT ck_modelivraison_tarif CHECK (tarif >= 0)
);

CREATE TABLE Commande
(
    idCommande       DECIMAL(5),
    dateCommande     DATE NOT NULL,
    statut           VARCHAR(20) NOT NULL,
    montantTotal     DECIMAL(8,2) NOT NULL,
    fraisLivraison   DECIMAL(6,2) NOT NULL,
    numeroSuivi      VARCHAR(30),
    idClient         DECIMAL(5) NOT NULL,
    idAdresse        DECIMAL(5),
    idModeLivraison  DECIMAL(5) NOT NULL,
    CONSTRAINT pk_commande PRIMARY KEY (idCommande),
    CONSTRAINT fk_commande_client FOREIGN KEY (idClient) REFERENCES Client(idClient),
    CONSTRAINT fk_commande_adresse FOREIGN KEY (idAdresse) REFERENCES Adresse(idAdresse),
    CONSTRAINT fk_commande_modelivraison FOREIGN KEY (idModeLivraison) REFERENCES ModeLivraison(idModeLivraison),
    CONSTRAINT ck_commande_statut CHECK (statut IN ('EN_ATTENTE_PAIEMENT', 'PAYEE', 'EN_PREPARATION', 'EXPEDIEE', 'LIVREE', 'ANNULEE')),
    CONSTRAINT ck_commande_montant CHECK (montantTotal >= 0),
    CONSTRAINT ck_commande_frais CHECK (fraisLivraison >= 0)
);

CREATE TABLE LigneCommande
(
    idCommande     DECIMAL(5),
    idDeclinaison  DECIMAL(5),
    quantite       DECIMAL(4) NOT NULL,
    prixUnitaire   DECIMAL(8,2) NOT NULL,
    CONSTRAINT pk_lignecommande PRIMARY KEY (idCommande, idDeclinaison),
    CONSTRAINT fk_lignecommande_commande FOREIGN KEY (idCommande) REFERENCES Commande(idCommande),
    CONSTRAINT fk_lignecommande_declinaison FOREIGN KEY (idDeclinaison) REFERENCES Declinaison(idDeclinaison),
    CONSTRAINT ck_lignecommande_quantite CHECK (quantite > 0),
    CONSTRAINT ck_lignecommande_prix CHECK (prixUnitaire >= 0)
);

CREATE TABLE Reglement
(
    idReglement    DECIMAL(5),
    montant        DECIMAL(8,2) NOT NULL,
    typeReglement  VARCHAR(20) NOT NULL,
    idCommande     DECIMAL(5) NOT NULL,
    CONSTRAINT pk_reglement PRIMARY KEY (idReglement),
    CONSTRAINT fk_reglement_commande FOREIGN KEY (idCommande) REFERENCES Commande(idCommande),
    CONSTRAINT ck_reglement_montant CHECK (montant > 0),
    CONSTRAINT ck_reglement_type CHECK (typeReglement IN ('CB', 'PAYPAL', 'APPLE_GOOGLE_PAY'))
);


-- =====================================================================
-- 4. Avis
-- =====================================================================

CREATE TABLE Avis
(
    idAvis       DECIMAL(5),
    note         DECIMAL(1) NOT NULL,
    commentaire  VARCHAR(250),
    dateAvis     DATE NOT NULL,
    reponse      VARCHAR(250),
    idClient     DECIMAL(5) NOT NULL,
    idProduit    DECIMAL(5) NOT NULL,
    CONSTRAINT pk_avis PRIMARY KEY (idAvis),
    CONSTRAINT uk_avis_client_produit UNIQUE (idClient, idProduit),
    CONSTRAINT fk_avis_client FOREIGN KEY (idClient) REFERENCES Client(idClient),
    CONSTRAINT fk_avis_produit FOREIGN KEY (idProduit) REFERENCES Produit(idProduit),
    CONSTRAINT ck_avis_note CHECK (note BETWEEN 1 AND 5)
);

CREATE TABLE PhotoAvis
(
    idPhotoAvis  DECIMAL(5),
    url          VARCHAR(250) NOT NULL,
    idAvis       DECIMAL(5) NOT NULL,
    CONSTRAINT pk_photoavis PRIMARY KEY (idPhotoAvis),
    CONSTRAINT fk_photoavis_avis FOREIGN KEY (idAvis) REFERENCES Avis(idAvis)
);


-- =====================================================================
-- 5. Boutique et stock interne
-- =====================================================================

CREATE TABLE Employe
(
    idEmploye  DECIMAL(5),
    nom        VARCHAR(50) NOT NULL,
    prenom     VARCHAR(50) NOT NULL,
    mdp        VARCHAR(255) NOT NULL,
    login      VARCHAR(30) NOT NULL,
    role       VARCHAR(10) NOT NULL,
    CONSTRAINT pk_employe PRIMARY KEY (idEmploye),
    CONSTRAINT uk_employe_login UNIQUE (login),
    CONSTRAINT ck_employe_role CHECK (role IN ('GERANT', 'VENDEUR'))
);

CREATE TABLE Fournisseur
(
    idFournisseur   DECIMAL(5),
    nomFournisseur  VARCHAR(100) NOT NULL,
    email           VARCHAR(100),
    CONSTRAINT pk_fournisseur PRIMARY KEY (idFournisseur)
);

CREATE TABLE Reception
(
    idReception    DECIMAL(5),
    dateReception  DATE NOT NULL,
    quantiteRecue  DECIMAL(4) NOT NULL,
    idFournisseur  DECIMAL(5) NOT NULL,
    idEmploye      DECIMAL(5) NOT NULL,
    idDeclinaison  DECIMAL(5) NOT NULL,
    CONSTRAINT pk_reception PRIMARY KEY (idReception),
    CONSTRAINT fk_reception_fournisseur FOREIGN KEY (idFournisseur) REFERENCES Fournisseur(idFournisseur),
    CONSTRAINT fk_reception_employe FOREIGN KEY (idEmploye) REFERENCES Employe(idEmploye),
    CONSTRAINT fk_reception_declinaison FOREIGN KEY (idDeclinaison) REFERENCES Declinaison(idDeclinaison),
    CONSTRAINT ck_reception_quantite CHECK (quantiteRecue > 0)
);

CREATE TABLE Inventaire
(
    idInventaire    DECIMAL(5),
    dateInventaire  DATE NOT NULL,
    stockAvant      DECIMAL(5) NOT NULL,
    stockReel       DECIMAL(5) NOT NULL,
    idEmploye       DECIMAL(5) NOT NULL,
    idDeclinaison   DECIMAL(5) NOT NULL,
    CONSTRAINT pk_inventaire PRIMARY KEY (idInventaire),
    CONSTRAINT fk_inventaire_employe FOREIGN KEY (idEmploye) REFERENCES Employe(idEmploye),
    CONSTRAINT fk_inventaire_declinaison FOREIGN KEY (idDeclinaison) REFERENCES Declinaison(idDeclinaison),
    CONSTRAINT ck_inventaire_avant CHECK (stockAvant >= 0),
    CONSTRAINT ck_inventaire_reel CHECK (stockReel >= 0)
);

CREATE TABLE VenteBoutique
(
    idVente        DECIMAL(5),
    dateVente      DATE NOT NULL,
    quantite       DECIMAL(4) NOT NULL,
    prixUnitaire   DECIMAL(8,2) NOT NULL,
    idEmploye      DECIMAL(5) NOT NULL,
    idDeclinaison  DECIMAL(5) NOT NULL,
    CONSTRAINT pk_venteboutique PRIMARY KEY (idVente),
    CONSTRAINT fk_venteboutique_employe FOREIGN KEY (idEmploye) REFERENCES Employe(idEmploye),
    CONSTRAINT fk_venteboutique_declinaison FOREIGN KEY (idDeclinaison) REFERENCES Declinaison(idDeclinaison),
    CONSTRAINT ck_venteboutique_quantite CHECK (quantite > 0),
    CONSTRAINT ck_venteboutique_prix CHECK (prixUnitaire >= 0)
);