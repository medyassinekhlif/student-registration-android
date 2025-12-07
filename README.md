# Student Registration Form - Android App

Une application Android de formulaire d'inscription pour étudiants, développée en Java avec Android Studio.

## Fonctionnalités

- **Informations personnelles** : Saisie du nom, prénom et date de naissance
- **Sélection des langues** : Arabe, Français, Anglais (multi-sélection)
- **Choix de filière** : DSI1, DSI2, DSI3, RSI3, GLSI3
- **Sélection du groupe** : Groupe 1, 2, ou 3 (le groupe 3 n'est disponible que pour GLSI3)
- **Affichage du résumé** : Visualisation de toutes les informations saisies
- **Boutons d'action** : Valider, Réinitialiser, Quitter
- **Suivi du cycle de vie** : Affichage des méthodes du cycle de vie Android via Toast

## Technologies utilisées

- **Langage** : Java
- **SDK Android** : API 34 (Android 14)
- **Build System** : Gradle (Kotlin DSL)
- **IDE recommandé** : Android Studio

## Prérequis

- Android Studio (dernière version stable)
- JDK 17 ou supérieur
- Android SDK API 34
- Gradle 8.x

## Installation et exécution

1. **Cloner le repository**
   ```bash
   git clone https://github.com/VOTRE_USERNAME/student-registration-android.git
   cd student-registration-android
   ```

2. **Ouvrir le projet dans Android Studio**
   - Lancez Android Studio
   - Sélectionnez "Open an existing project"
   - Naviguez vers le dossier du projet

3. **Synchroniser Gradle**
   - Android Studio synchronisera automatiquement les dépendances
   - Si ce n'est pas le cas, cliquez sur "Sync Project with Gradle Files"

4. **Exécuter l'application**
   - Connectez un appareil Android ou lancez un émulateur
   - Cliquez sur le bouton "Run" (▶️) ou utilisez `Shift + F10`

## Utilisation

1. Remplissez les champs du formulaire :
   - Nom et prénom
   - Date de naissance (jour, mois, année)
   - Sélectionnez vos langues
   - Choisissez votre filière
   - Sélectionnez votre groupe

2. Cliquez sur **Valider** pour afficher le résumé

3. Utilisez **Réinitialiser** pour effacer tous les champs

4. Cliquez sur **Quitter** pour fermer l'application

## Structure du projet

```
app/src/main/
├── java/com/example/tp2/
│   └── MainActivity.java          # Activité principale avec la logique du formulaire
├── res/
│   ├── layout/
│   │   └── activity_main.xml      # Interface utilisateur
│   ├── values/
│   │   └── strings.xml            # Ressources textuelles
│   └── mipmap/                    # Icônes de l'application
└── AndroidManifest.xml            # Configuration de l'application
```

## Contexte académique

Ce projet a été développé dans le cadre d'un travail pratique (TP2) pour l'apprentissage du développement Android et la compréhension du cycle de vie des activités.

## Licence

Ce projet est développé à des fins éducatives.

## Auteur

Projet réalisé dans le cadre d'un cours de développement mobile Android.
