
CREATE DATABASE ReservationDB;
USE ReservationDB;

CREATE TABLE Utilisateur (
                             id INT AUTO_INCREMENT PRIMARY KEY,
                             nom VARCHAR(100) NOT NULL,
                             email VARCHAR(150) UNIQUE NOT NULL,
                             motDePasse VARCHAR(255) NOT NULL,
                             role VARCHAR(20) NOT NULL
);

CREATE TABLE Salle (
                       id INT AUTO_INCREMENT PRIMARY KEY,
                       nom VARCHAR(100) NOT NULL,
                       type VARCHAR(50),
                       capacite INT NOT NULL,
                       disponible BOOLEAN DEFAULT TRUE
);

CREATE TABLE Reservation (
                             id INT AUTO_INCREMENT PRIMARY KEY,
                             idUtilisateur INT NOT NULL,
                             idSalle INT NOT NULL,
                             date DATE NOT NULL,
                             heureDebut TIME NOT NULL,
                             heureFin TIME NOT NULL,
                             motif VARCHAR(255),
                             statut VARCHAR(30),

                             FOREIGN KEY (idUtilisateur)
                                 REFERENCES Utilisateur(id),

                             FOREIGN KEY (idSalle)
                                 REFERENCES Salle(id)
);

INSERT INTO Utilisateur(nom,email,motDePasse,role)
VALUES
    ('Admin','admin','admin','ADMIN'),
    ('Etudiant','user','user','USER');

INSERT INTO Salle(nom,type,capacite,disponible)
VALUES
    ('Salle A','Cours',30,TRUE),
    ('Salle B','TP',20,TRUE),
    ('Amphi 1','Amphitheatre',120,TRUE);
