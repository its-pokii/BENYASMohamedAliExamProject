# Gestion des Réservations de Salles

## 1. Présentation du projet

Cette application Java permet de gérer les réservations des salles au sein d'un établissement.

Elle utilise plusieurs concepts Java :
- **Java Swing** : interface graphique.
- **MySQL** : gestion de la base de données.
- **JDBC** : connexion entre Java et MySQL.
- **TCP Sockets** : communication entre le client et le serveur.
- **Threads** : gestion de plusieurs clients simultanément.
- **Synchronization** : contrôle de l'accès aux ressources partagées.
- **Serialization** : échange d'objets Java.
- **CSV** : exportation des réservations.
- **Logging** : enregistrement des opérations dans un fichier `logs.txt`.

## 2. Technologies utilisées

- Java
- MySQL
- JDBC
- Java Swing
- TCP Sockets
- IntelliJ IDEA
- XAMPP / phpMyAdmin

## 3. Installation et configuration

### Étape 1 : Préparer la base de données

1. Ouvrir XAMPP.
2. Démarrer **Apache** et **MySQL**.
3. Ouvrir phpMyAdmin : http://localhost/phpmyadmin
4. Créer une base de données nommée :

   `reservationdb`

5. Exécuter le script SQL fourni dans le projet pour créer les tables et ajouter les données initiales.

### Étape 2 : Configurer la connexion MySQL

Vérifier les informations dans `DatabaseConnection.java` :

- URL : `jdbc:mysql://localhost:3306/reservationdb`
- Username : `root`
- Password : ` ` (vide par défaut sur XAMPP)

Si nécessaire, modifier ces informations selon votre configuration MySQL.

### Étape 3 : Ajouter MySQL Connector

Ajouter le fichier **MySQL Connector/J** aux dépendances du projet dans IntelliJ IDEA.

## 4. Identifiants de connexion

Utiliser les comptes suivants pour accéder à l'application :

| Rôle | Email | Mot de passe |
|---|---|---|
| Administrateur | admin | admin |
| Utilisateur | user | user |

*Remarque : ces identifiants doivent correspondre aux comptes enregistrés dans la table `Utilisateur` de la base de données.*

## 5. Lancement de l'application

Respecter l'ordre suivant :

1. Démarrer XAMPP (Apache et MySQL).
2. Vérifier que la base de données `reservationdb` existe.
3. Lancer `Serveur.java`.
4. Lancer `LoginFrame.java` pour ouvrir l'interface graphique.
5. Se connecter avec l'un des comptes disponibles.

## 6. Fonctionnalités

- Authentification des utilisateurs.
- Consultation des salles disponibles.
- Création de réservations.
- Communication entre client et serveur.
- Gestion de plusieurs connexions avec les Threads.
- Synchronisation des opérations.
- Sérialisation et désérialisation des objets.
- Exportation des réservations au format CSV.
- Enregistrement des opérations dans `logs.txt`.

## 7. Fichiers générés

| Fichier | Description |
|---|---|
| `reservations.csv` | Exportation des réservations |
| `reservation.ser` | Objet réservation sérialisé |
| `logs.txt` | Historique des opérations |

Ces fichiers sont générés dans le répertoire de travail de l'application lors de l'exécution des fonctionnalités correspondantes.

