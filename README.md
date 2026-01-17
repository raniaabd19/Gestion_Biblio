# Système de Gestion de Bibliothèque (Console) — Projet de fin de semestre Java

## Description
Application console permettant de gérer une bibliothèque : livres, adhérents et emprunts.

## Fonctionnalités
### Livres
- Ajouter / supprimer un livre
- Rechercher par titre / auteur / ISBN
- Afficher la liste des livres (avec disponibilité)

### Adhérents
- Ajouter un adhérent
- Afficher la liste des adhérents

### Emprunts
- Emprunter un livre (vérifie disponibilité)
- Retourner un livre
- Historique des emprunts d’un adhérent
- Limite : max 3 emprunts simultanés par adhérent

### Bonus (persistance)
- Sauvegarde automatique des livres et adhérents dans `data/`
- Chargement automatique au démarrage

## Lancement
- Ouvrir le projet dans IntelliJ
- Lancer `Main.java` (Run Main)

## Format des fichiers (data/)
- `data/livres.csv` : `titre;auteur;isbn;annee;disponible`
- `data/adherents.csv` : `id;nom;prenom`

## Démonstration rapide
1) `2` Afficher livres
2) `1` Ajouter livre
3) `7` Emprunter (id + isbn)
4) Quitter `0`
5) Relancer → `2` : les livres ajoutés sont toujours présents
