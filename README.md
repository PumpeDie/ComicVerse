# ComicVerse

Une application Java permettant d'explorer l'univers des comics via l'API Comic Vine.

## Description

ComicVerse est une interface graphique de visualisation et de gestion de comics qui permet aux utilisateurs de :

- Rechercher des comics et des personnages
- Gérer une bibliothèque personnelle 
- Sauvegarder des favoris
- Suivre sa progression de lecture
- (Obtenir des recommandations personnalisées) [//]: # (TODO : Fonctionnalité à implémenter)

## Fonctionnalités principales

- **Recherche** : Recherche de comics et personnages via l'API Comic Vine
- **Gestion de compte** : Système de connexion/inscription 
- **Bibliothèque** : Gestion des comics en cours de lecture
- **Favoris** : Sauvegarde des comics préférés
- **Recommandations** : Suggestions basées sur les dernières sorties [//]: # (TODO : Fonctionnalité à implémenter)

## Technologies utilisées

- Java 17
- Comic Vine API
- Swing (Interface graphique)
- Maven
- SQLite
- JUnit 5 & Mockito (Tests)
- Jackson (Parsing JSON)
- FlatLaf (Thème graphique)

## Installation

1. Cloner le repository
2. Configurer le fichier `src/main/resources/config.properties` avec votre clé API Comic Vine
3. Compiler avec Maven :
```bash
mvn clean package
```
4. Exécuter le JAR généré :
```bash
java -jar target/ComicVerse-1.0-SNAPSHOT.jar
```

## Structure du projet

```
src/
├── main/
│   ├── java/fr/tse/fise2/
│   │   ├── api/            # Accès à l'API Comic Vine
│   │   ├── controller/     # Contrôleurs MVC
│   │   ├── db/             # Gestion base de données
│   │   ├── exception/      # Exceptions personnalisées
│   │   ├── model/          # Classes modèles
│   │   ├── service/        # Services métier
│   │   └── ui/             # Interface utilisateur
│   │       ├── components/ # Composants Swing personnalisés
│   │       └── panels/     # Panneaux principaux
│   └── resources/          # Ressources (images, config, etc.)
└── test/                   # Tests unitaires
```

## Documentation

La documentation complète du projet est disponible dans le dossier `docs/` :

### Documentation Technique
- [API Client et Extracteurs](docs/features/api.md)
- [Système de Recommandations](docs/features/recommandations.md)

## Contributeurs

- Anthony SILVA-RAYNAL
- Lauriane TUTALAMO 
- Luc SHANG
- *** ***
- Vivien KIM

## Licence

Ce projet est sous licence MIT. Voir le fichier [LICENSE](LICENSE) pour plus de détails.