# RecipeManager

Application Android de gestion de recettes développée avec Kotlin et Jetpack Compose.

## Fonctionnalités

- Page d'accueil "Mes Recettes"
- Création de dossiers et de sous-dossiers
- Création, consultation et modification de recettes
- Champs de recette : nom, description, ingrédients et instructions
- Recherche de recettes par nom
- Navigation entre la liste et le détail d'une recette
- Persistance locale avec Room
- Thème Material 3 avec couleurs personnalisées, police Montserrat et dark mode

## Technologies

- Android Studio
- Kotlin
- Jetpack Compose
- Material 3
- Navigation Compose
- ViewModel
- Room
- Coroutines et Flow

## Lancement

1. Ouvrir le dossier du projet dans Android Studio.
2. Synchroniser Gradle si Android Studio le demande.
3. Lancer l'application sur un émulateur ou un appareil Android.

Commande possible depuis la racine du projet :

```bash
./gradlew assembleDebug
```

## APK de debug

Après compilation, l'APK debug est généré ici :

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Clés API

Aucune clé API n'est nécessaire. L'application utilise Room pour stocker les données localement sur l'appareil.
