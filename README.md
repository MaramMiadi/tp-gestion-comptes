# TP - Comptes Bancaires

Exercice Java : comptes courants + épargne, exceptions, PostgreSQL simple.

## Classes
- Compte.java  
- CompteEpargne.java  
- MontantNonValideException.java  
- DBConnection.java  
- TestCompte.java (main)

## Ce que fait le programme
Lit la table `compte` dans la base `banque` et affiche chaque compte.

## Préparation (une seule fois)

```sql
CREATE DATABASE banque;

CREATE TABLE compte (
    id           SERIAL PRIMARY KEY,
    proprietaire VARCHAR(100) NOT NULL,
    solde        NUMERIC(12,2) DEFAULT 0.00
);

-- optionnel : quelques lignes de test
INSERT INTO compte (proprietaire, solde) VALUES
('Maram',  1800.50),
('Ahmed',   750.00);



Configuration
Modifier les identifiants dans DBConnection.java :
Javaprivate static final String PASSWORD = "ton_mot_de_passe";
Lancer
Bashjavac *.java
java TestCompte
