# Choix techniques

## Décision 1 - Room plutôt qu'une API REST

Room a été choisi pour permettre à l'application de fonctionner hors ligne. Les recettes, dossiers et sous-dossiers sont stockés localement, ce qui correspond bien à une application personnelle de gestion de recettes.

## Décision 2 - ViewModel pour séparer logique et interface

La logique de chargement, création, suppression et recherche est placée dans les ViewModels. Les écrans Compose restent concentrés sur l'affichage et réagissent aux états exposés par les ViewModels.

## Décision 3 - Navigation Compose avec routes

L'application utilise un NavHost avec une route d'accueil et une route de détail de recette. Cela permet de passer de la liste au formulaire d'une recette en conservant une structure claire et évolutive.

## Décision 4 - Composables réutilisables

Les cartes de dossiers et de recettes sont découpées en composables paramétrés. Cela évite de dupliquer l'interface et rend le code plus facile à faire évoluer.

## Décision 5 - Thème Material 3 personnalisé

Le thème utilise MaterialTheme avec les couleurs Blue Mirage (#0E88B0) et Amber Smoke (#F2E0D0), la police Montserrat et un dark mode basé sur isSystemInDarkTheme. Le support des couleurs dynamiques Android est prévu en option.

## Difficulté rencontrée

La création de recette fermait la popup sans ouvrir le formulaire. Le problème venait du fait que l'id généré par Room n'était pas utilisé pour naviguer vers l'écran de détail. La solution a été de récupérer l'id retourné par l'insertion, puis d'appeler la navigation vers la route de détail.

Une deuxième difficulté venait du chargement des recettes dans un dossier : la collecte des sous-dossiers bloquait celle des recettes. La solution a été de gérer des jobs séparés pour les dossiers, les recettes et la recherche.

Une autre difficulté venait de l'intégration de room avec ksp qui posait problème a cause de version dans un premier temps il a fallut que j'ajoute directement la bonne version dans libs.version.toml et il a aussi fallu que j'ajoute cette ligne : android.disallowKotlinSourceSets=false dans gradle.properties car KSP essayer d’ajouter ses sources via kotlin.sourceSets, ce qui est interdit dans ton setup Android récent.

## Avec plus de temps

J'ajouterais une édition plus complète avec validation des champs, une confirmation avant suppression, des tests instrumentés Compose et une meilleure organisation visuelle des ingrédients sous forme de liste. J'améliorerai aussi le style golbal de l'application car actuellement il est tres basique et j'améliorerai le tri des recettes pour que cela se fasse automatiquement par catégorie (en utilisant l'IA par exemple) et ainsi se passer de la creation de dossier et sous dossier car elles seraient automatiquement trié
je rajouterai aussi une fonctionnalité pour prévoir ses repas de la semaine cela permettrait d'afficher toutes les recettes que tu feras pendant la semaine et générerai une liste de course pour la semaine
