# Solution MySQL 9 - Créer un nouvel utilisateur

Dans phpMyAdmin, exécute ces commandes SQL:

```sql
-- Créer un nouvel utilisateur avec mot de passe
CREATE USER 'appuser'@'localhost' IDENTIFIED BY 'app123';

-- Donner tous les droits sur la base
GRANT ALL PRIVILEGES ON gestion_parc.* TO 'appuser'@'localhost';

-- Appliquer les droits
FLUSH PRIVILEGES;
```

 Ensuite utilise:
- User: `appuser`
- Password: `app123