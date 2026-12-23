# Gestionnaire de notes

Petit programme Java en console pour enregistrer ses notes et calculer sa moyenne.

## Contexte

Projet réalisé dans le cadre du TP GitHub de Culture Numérique 3 (EPF, 2A).
Le but du TP est de suivre un projet avec Git et GitHub : commits réguliers,
documentation et version finale figée par un tag.

## Objectifs

- Calculer une moyenne qui tient compte des coefficients.
- Utiliser les notions de Java vues en 2A : classes, `ArrayList`, `Scanner`, boucles.
- Garder un historique Git où chaque commit correspond à une étape.

## Fonctionnalités

- Ajouter une note (matière, note sur 20, coefficient de 0,5 à 10)
- Afficher toutes les notes
- Calculer la moyenne générale pondérée
- Calculer la moyenne de chaque matière
- Supprimer une note
- Redemander la saisie quand elle est invalide (texte, note hors de 0-20...)

## Technologies

- Java (JDK 8 ou plus récent), sans bibliothèque externe
- Git et GitHub

## Organisation

```
src/
  Note.java              une note : matière, valeur, coefficient
  GestionnaireNotes.java la liste des notes et les calculs
  Main.java              le menu et la lecture du clavier
  TestGestionnaire.java  les tests des calculs
```

## Lancer le programme

Dans un terminal, à la racine du projet :

```
javac -encoding UTF-8 -d bin src/*.java
java -cp bin Main
```

Lancer les tests :

```
java -cp bin TestGestionnaire
```

Avec NetBeans : créer un projet Java vide, copier les fichiers de `src/` dans
le « default package », puis lancer `Main`.

Les nombres se tapent avec une virgule : `12,5` et pas `12.5`.

## Limites

- Les notes sont perdues à la fermeture : il n'y a pas de sauvegarde dans un fichier.
- Dans l'invite de commandes Windows, les accents peuvent mal s'afficher selon les réglages.

## Utilisation de l'IA

Projet réalisé avec Claude (Anthropic), l'usage de l'IA étant conseillé pour ce TP.
