# 🎨 Icône de l'application Bloc Note

## Icône générée

Une icône moderne a été générée pour l'application "Bloc Note". Vous pouvez la trouver dans le répertoire des artifacts.

## Icône vectorielle Android

L'application utilise également une icône vectorielle personnalisée intégrée dans le code Android :

### Fichiers d'icône
- **Foreground** : `/app/src/main/res/drawable/ic_launcher_foreground.xml`
  - Design d'un bloc-notes avec des lignes et un stylo
  - Couleurs : Blanc (#FFFFFF), Bleu (#2196F3, #1976D2), Gris foncé (#424242)

- **Background** : `/app/src/main/res/drawable/ic_launcher_background.xml`
  - Dégradé sombre (#1E1E1E → #121212)

### Configuration
Les icônes sont configurées dans :
- `/app/src/main/res/mipmap-anydpi/ic_launcher.xml`
- `/app/src/main/res/mipmap-anydpi/ic_launcher_round.xml`

## Utilisation de l'icône générée (optionnel)

Si vous souhaitez utiliser l'icône PNG générée au lieu de l'icône vectorielle :

1. Créez des versions de l'icône pour différentes densités :
   - **mdpi** : 48x48 px
   - **hdpi** : 72x72 px
   - **xhdpi** : 96x96 px
   - **xxhdpi** : 144x144 px
   - **xxxhdpi** : 192x192 px

2. Placez les fichiers dans les répertoires correspondants :
   - `/app/src/main/res/mipmap-mdpi/ic_launcher.png`
   - `/app/src/main/res/mipmap-hdpi/ic_launcher.png`
   - etc.

3. Vous pouvez utiliser un outil en ligne comme [Android Asset Studio](https://romannurik.github.io/AndroidAssetStudio/) pour générer automatiquement toutes les tailles.

## Design de l'icône

L'icône représente :
- 📝 Un bloc-notes avec des lignes horizontales
- ✏️ Un stylo en position d'écriture
- 🎨 Des couleurs bleues cohérentes avec le thème de l'application
- 🌙 Un arrière-plan sombre moderne

Cette icône reflète parfaitement la fonction de l'application : prendre des notes de manière simple et élégante.
