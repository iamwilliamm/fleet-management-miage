-- =============================================
-- SCHEMA BASE DE DONNÉES - GESTION PARC AUTO
-- MIAGE Holding
-- =============================================

-- Table UTILISATEUR
CREATE TABLE utilisateur (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(50) NOT NULL,
    prenom VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE,
    login VARCHAR(50) UNIQUE NOT NULL,
    mot_de_passe VARCHAR(255) NOT NULL,
    privilege VARCHAR(20) NOT NULL DEFAULT 'UTILISATEUR',
    date_creation DATE NOT NULL,
    actif BOOLEAN DEFAULT TRUE
);

-- Table VEHICULE
CREATE TABLE vehicule (
    id INT PRIMARY KEY AUTO_INCREMENT,
    marque VARCHAR(50) NOT NULL,
    modele VARCHAR(50) NOT NULL,
    immatriculation VARCHAR(20) UNIQUE NOT NULL,
    numero_serie VARCHAR(50) UNIQUE,
    date_achat DATE,
    date_mise_service DATE NOT NULL,
    etat VARCHAR(30) DEFAULT 'DISPONIBLE',
    kilometrage DECIMAL(10,2) DEFAULT 0,
    type_carburant VARCHAR(20),
    date_derniere_revision DATE,
    couleur VARCHAR(30),
    prix_achat DECIMAL(12,2),
    photo BLOB,
    observations TEXT
);

-- Table MISSION
CREATE TABLE mission (
    id INT PRIMARY KEY AUTO_INCREMENT,
    libelle VARCHAR(100) NOT NULL,
    description TEXT,
    date_debut DATE NOT NULL,
    date_fin DATE,
    destination VARCHAR(100),
    kilometrage_prevu DECIMAL(10,2),
    kilometrage_realise DECIMAL(10,2),
    etat VARCHAR(20) DEFAULT 'EN_COURS',
    id_vehicule INT,
    id_responsable INT,
    FOREIGN KEY (id_vehicule) REFERENCES vehicule(id) ON DELETE SET NULL,
    FOREIGN KEY (id_responsable) REFERENCES utilisateur(id) ON DELETE SET NULL
);

-- Table ASSURANCE
CREATE TABLE assurance (
    id INT PRIMARY KEY AUTO_INCREMENT,
    type_assurance VARCHAR(30) NOT NULL,
    assureur VARCHAR(50) NOT NULL,
    numero_police VARCHAR(50) UNIQUE NOT NULL,
    date_debut DATE NOT NULL,
    date_fin DATE NOT NULL,
    montant DECIMAL(10,2) NOT NULL,
    id_vehicule INT,
    document_scan BLOB,
    date_creation DATE NOT NULL,
    FOREIGN KEY (id_vehicule) REFERENCES vehicule(id) ON DELETE SET NULL
);

-- Table VISITE_TECHNIQUE
CREATE TABLE visite_technique (
    id INT PRIMARY KEY AUTO_INCREMENT,
    date_prevue DATE NOT NULL,
    date_realisee DATE,
    resultat VARCHAR(30),
    montant DECIMAL(10,2),
    centre_controle VARCHAR(100),
    observations TEXT,
    id_vehicule INT,
    certifie_scan BLOB,
    FOREIGN KEY (id_vehicule) REFERENCES vehicule(id) ON DELETE SET NULL
);

-- Table REPARATION
CREATE TABLE reparation (
    id INT PRIMARY KEY AUTO_INCREMENT,
    type_reparation VARCHAR(30) NOT NULL,
    description TEXT,
    date_debut DATE NOT NULL,
    date_fin DATE,
    montant DECIMAL(10,2),
    atelier VARCHAR(100),
    etat VARCHAR(20) DEFAULT 'EN_ATTENTE',
    id_vehicule INT,
    FOREIGN KEY (id_vehicule) REFERENCES vehicule(id) ON DELETE SET NULL
);

-- Table AFFECTATION
CREATE TABLE affectation (
    id INT PRIMARY KEY AUTO_INCREMENT,
    date_debut DATE NOT NULL,
    date_fin DATE,
    observations TEXT,
    id_vehicule INT NOT NULL,
    id_utilisateur INT NOT NULL,
    FOREIGN KEY (id_vehicule) REFERENCES vehicule(id) ON DELETE CASCADE,
    FOREIGN KEY (id_utilisateur) REFERENCES utilisateur(id) ON DELETE CASCADE
);

-- Table HISTORIQUE
CREATE TABLE historique (
    id INT PRIMARY KEY AUTO_INCREMENT,
    operation VARCHAR(20) NOT NULL,
    table_modifiee VARCHAR(50) NOT NULL,
    id_entite INT NOT NULL,
    old_value TEXT,
    new_value TEXT,
    date_operation DATETIME NOT NULL,
    id_utilisateur INT,
    FOREIGN KEY (id_utilisateur) REFERENCES utilisateur(id) ON DELETE SET NULL
);

-- Index pour optimiser les recherches
CREATE INDEX idx_veicule_etat ON vehicule(etat);
CREATE INDEX idx_mission_etat ON mission(etat);
CREATE INDEX idx_mission_vehicule ON mission(id_vehicule);
CREATE INDEX idx_assurance_vehicule ON assurance(id_vehicule);
CREATE INDEX idx_visite_vehicule ON visite_technique(id_vehicule);
CREATE INDEX idx_reparation_vehicule ON reparation(id_vehicule);
CREATE INDEX idx_affectation_vehicule ON affectation(id_vehicule);
CREATE INDEX idx_affectation_utilisateur ON affectation(id_utilisateur);
CREATE INDEX idx_historique_date ON historique(date_operation);

-- =============================================
-- DONNÉES DE TEST INITIALES
-- =============================================

-- Insertion d'un administrateur par défaut (mot de passe: admin123)
INSERT INTO utilisateur (nom, prenom, email, login, mot_de_passe, privilege, date_creation, actif)
VALUES ('Diarra', 'Mamadou', 'm.diarra@miageholding.ci', 'admin', 'admin123', 'ADMIN', CURDATE(), TRUE);

-- Insertion d'un utilisateur standard par défaut (mot de passe: user123)
INSERT INTO utilisateur (nom, prenom, email, login, mot_de_passe, privilege, date_creation, actif)
VALUES ('Koita', 'Abdoulaye', 'a.koita@miageholding.ci', 'user', 'user123', 'UTILISATEUR', CURDATE(), TRUE);