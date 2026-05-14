# MANUEL D'INSTALLATION
## Application de Gestion du Parc Automobile - MIAGE Holding

---

## 1. PRÉREQUIS

### 1.1 Matériel
- Processeur: Intel Core i5 ou équivalent
- Mémoire RAM: 4 Go minimum (8 Go recommandés)
- Espace disque: 500 Mo minimum

### 1.2 Logiciel
- **Système d'exploitation**: Windows 10/11
- **Java**: JDK 17+ (JDK 21 recommandé)
- **Base de données**: MySQL 8.0+ ou MySQL 9.x (WampServer)
- **IDE**: IntelliJ IDEA Community Edition
- **JavaFX SDK**: 17.0.2

---

## 2. INSTALLATION

### 2.1 WampServer (MySQL)

1. Installez WampServer
2. Lancez WampServer (icône verte)
3. Accédez à phpMyAdmin: http://localhost/phpmyadmin
4. Créez une nouvelle base de données:
   - Nom: `gestion_parc`
   - Interclassement: `utf8mb4_general_ci`

### 2.2 Import du schéma

1. Cliquez sur la base `gestion_parc`
2. Onglet **Importer**
3. Choisissez le fichier `schema.sql` situé dans:
   `src/main/resources/schema.sql`
4. Cliquez **Exécuter**

### 2.3 Mise à jour des mots de passe

Dans phpMyAdmin, onglet **SQL**, exécutez:

```sql
UPDATE utilisateur SET mot_de_passe = 'admin123' WHERE login = 'admin';
UPDATE utilisateur SET mot_de_passe = 'user123' WHERE login = 'user';
```

### 2.4 Configuration IntelliJ

1. Ouvrez le projet dans IntelliJ IDEA
2. File > Project Structure > Project:
   - SDK: Choisissez JDK 17+
   - Language level: 17
3. File > Project Structure > Modules:
   - Dépendances: Ajoutez JavaFX SDK

### 2.5 Configuration JavaFX

1. Dans le projet, copiez le dossier `javafx-sdk` fourni
2. Run > Edit Configurations...
3. Ajoutez dans **VM options**:
```
--module-path "chemin/vers/javafx-sdk/javafx-sdk-17.0.2/lib" --add-modules javafx.controls,javafx.fxml
```

---

## 3. COMPILATION ET LANCEMENT

### 3.1 Compilation

Dans IntelliJ:
- **Build** > **Rebuild Project**
- Ou utilisez Maven: **Maven** > **Reimport**

### 3.2 Lancement

- **Run** > **Run MainApplication**

---

## 4. CONNEXION À L'APPLICATION

Identifiants par défaut:
- **Login**: `admin`
- **Mot de passe**: `admin123`

Autres utilisateurs:
- **Login**: `user`
- **Mot de passe**: `user123`

---

## 5. STRUCTURE DU PROJET

```
Projet_Java_ING2_2026/
├── src/main/java/com/miageholding/gestionparc/
│   ├── model/          # Classes modèles
│   ├── dao/           # Accès données
│   ├── service/       # Services métier
│   ├── controller/    # Contrôleurs JavaFX
│   └── util/          # Utilitaires
├── src/main/resources/
│   ├── views/        # Fichiers FXML
│   └── css/          # Styles CSS
├── javafx-sdk/      # JavaFX SDK
├── pom.xml          # Configuration Maven
└── dbconfig.properties
```

---

## 6. DÉPANNAGE

### Erreur: "Unable to load authentication plugin"
- Solution: Ajoutez `&defaultAuth=mysql_native_password` dans l'URL

### Erreur: "JavaFX runtime components are missing"
- Solution: Configurez le module-path dans les VM options

### Erreur: "The url cannot be null"
- Solution: Le fichier dbconfig.properties doit être dans le dossier du projet

### Erreur: "Access denied" pour MySQL
- Solution: Vérifiez le mot de passe root dans phpMyAdmin
- MySQL Wamp: laissez le mot de passe vide

### Erreur: "Can't find bundle for base name"
- Solution:Utilisez FileInputStream au lieu de ResourceBundle

---

## 7. ASSISTANCE

En cas de problème:
- Vérifiez que WampServer est lancé (icône verte)
- Vérifiez que la base `gestion_parc` existe
- Vérifiez les logs dans la console IntelliJ