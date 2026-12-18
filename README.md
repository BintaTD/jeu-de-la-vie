# Simulateur générique de jeux de la vie

Projet de groupe en Java (Université de Caen Normandie, 2024-2025) : simulation du jeu de la vie de Conway, avec une extension au voisinage de Margolus et une version accélérée par Hashlife.

## Objectifs

1. **Version naïve** : parcours de la grille et application des règles de Conway (une cellule survit avec 2 ou 3 voisins, meurt sinon, une cellule morte naît avec exactement 3 voisins).
2. **Voisinage de Margolus** : grille découpée en blocs 2×2, avec règles personnalisées et alternance du point de départ à chaque étape.
3. **Hashlife** : représentation arborescente des motifs pour accélérer le calcul sur de grandes grilles et sur le long terme.

## Organisation du code

Le code se trouve dans `branches/src/projet/` :

| Paquet | Contenu |
|---|---|
| `game` | `Grille`, `Conway`, `ConwayHashLife`, `Noeud`, `Jeu` |
| `rules` | `Regles` |
| `element` | `Element`, `Human` |
| `affichage` | Fenêtres, boutons et canvas Swing |
| `play` | `MenuFrame` (menu de lancement) |
| `test` | Tests (`TestConway`, `TestGrille`, `TestConwayHashLife`, etc.) |

## Lancer le projet

Prérequis : JDK et Apache Ant.

```bash
cd branches
ant play     # compile et ouvre le menu (projet.play.MenuFrame)
ant test     # lance projet.test.TestLancement
```

## Documents

- Rapport : `trunk/rapport/rapport_version_finale.pdf`
- Présentation : `trunk/presentation/presentation.pdf`

## Répartition du travail

- **Carlos Basse** : classe `Conway`, version arborescente Hashlife
- **Binta Diallo** : classe `Grille`, voisinage de Margolus, une partie de l'interface de départ
- **Kylian Donneger** : classes `Element` et `Human`, affichage, interface `Jeu`

Enseignant : Grégory Bonnet. Chargée de TP : Marjorie Redon.
