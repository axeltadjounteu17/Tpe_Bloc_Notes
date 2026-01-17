# 📝 BlocNote - Application de Prise de Notes

![Version](https://img.shields.io/badge/version-1.0.0-blue.svg)
![Android](https://img.shields.io/badge/Android-5.0%2B-green.svg)
![Kotlin](https://img.shields.io/badge/Kotlin-1.9-purple.svg)

Une application moderne de prise de notes pour Android, développée avec **Jetpack Compose** et **Material Design 3**.

## ✨ Fonctionnalités

### 📱 Gestion des Notes
- ✅ Créer, modifier et supprimer des notes
- ✅ Interface intuitive et moderne
- ✅ Sauvegarde automatique
- ✅ Aperçu du contenu des notes
- ✅ Icônes dynamiques par catégorie

### 🎨 Personnalisation
- ✅ **Changement de thème** (Clair / Sombre / Système)
- ✅ Adaptation automatique à toutes les pages
- ✅ Persistance des préférences
- ✅ Transition fluide entre les thèmes

### ⚙️ Paramètres
- ✅ Page de paramètres complète
- ✅ Taille de texte ajustable
- ✅ Options de tri des notes
- ✅ Aperçu du contenu (activable/désactivable)
- ✅ Sauvegarde automatique

### ℹ️ À Propos
- ✅ Informations sur l'application
- ✅ Version et crédits
- ✅ Liens vers les politiques

## 🎨 Système de Thèmes

L'application propose **3 modes de thème** :

1. **🌓 Système par défaut** - Suit le thème de votre appareil
2. **☀️ Thème Clair** - Interface lumineuse et claire
3. **🌙 Thème Sombre** - Interface sombre pour réduire la fatigue oculaire

### Comment Changer de Thème ?

1. Ouvrez l'application
2. Appuyez sur l'icône ⚙️ **Paramètres**
3. Dans la section **APPARENCE**, tapez sur **"Thème"**
4. Sélectionnez votre thème préféré
5. Le changement est **instantané** ! ✨

![Comparaison des thèmes](docs/theme_comparison.png)
![Dialogue de sélection](docs/settings_dialog.png)

## 🏗️ Architecture

### Technologies Utilisées
- **Jetpack Compose** - UI moderne et déclarative
- **Material Design 3** - Design system de Google
- **DataStore** - Stockage des préférences
- **Kotlin Coroutines & Flow** - Programmation asynchrone
- **MVVM** - Architecture Model-View-ViewModel

### Structure du Projet
```
app/src/main/java/com/axeltadjounteu/blocnote/
├── data/
│   ├── NoteRepository.kt          # Gestion des notes
│   └── PreferencesManager.kt      # Gestion des préférences
├── model/
│   └── Note.kt                    # Modèle de données
├── ui/
│   ├── components/
│   │   ├── NoteItem.kt           # Composant carte de note
│   │   └── TopBar.kt             # Barre de titre
│   ├── screens/
│   │   ├── HomeScreen.kt         # Écran d'accueil
│   │   ├── EditNoteScreen.kt     # Éditeur de notes
│   │   ├── SettingsScreen.kt     # Paramètres
│   │   └── AboutScreen.kt        # À propos
│   ├── theme/
│   │   ├── Color.kt              # Palette de couleurs
│   │   ├── Theme.kt              # Configuration des thèmes
│   │   └── Type.kt               # Typographie
│   ├── viewmodel/
│   │   └── SettingsViewModel.kt  # ViewModel des paramètres
│   └── SuperNoteNavigation.kt     # Navigation
└── MainActivity.kt                # Point d'entrée
```

## 🎨 Palettes de Couleurs

### Thème Sombre 🌙
```kotlin
Background:   #0D1117  // Noir profond
Surface:      #161B22  // Gris foncé
Primary:      #2F81F7  // Bleu vibrant
OnSurface:    #FFFFFF  // Blanc
OnBackground: #FFFFFF  // Blanc
Error:        #DA3633  // Rouge
```

### Thème Clair ☀️
```kotlin
Background:   #F6F8FA  // Gris très clair
Surface:      #FFFFFF  // Blanc pur
Primary:      #0969DA  // Bleu GitHub
OnSurface:    #1F2328  // Noir texte
OnBackground: #1F2328  // Noir texte
Error:        #CF222E  // Rouge clair
```

## 🚀 Installation

### Prérequis
- Android Studio Hedgehog (2023.1.1) ou plus récent
- JDK 17 ou plus récent
- Android SDK 34
- Gradle 8.2+

### Étapes d'Installation

1. **Cloner le projet**
```bash
git clone https://github.com/votre-username/BlocNote.git
cd BlocNote
```

2. **Ouvrir dans Android Studio**
- Ouvrez Android Studio
- Sélectionnez "Open an Existing Project"
- Naviguez vers le dossier du projet
- Attendez la synchronisation Gradle

3. **Compiler et Lancer**
```bash
./gradlew assembleDebug
```

Ou utilisez le bouton ▶️ **Run** dans Android Studio.

## 📱 Configuration Minimale

- **Android**: 5.0 (Lollipop) - API 21+
- **RAM**: 2 GB minimum
- **Espace**: 50 MB

## 🧪 Tests

### Lancer les Tests
```bash
# Tests unitaires
./gradlew test

# Tests instrumentés
./gradlew connectedAndroidTest
```

## 📦 Compilation Release

```bash
./gradlew assembleRelease
```

L'APK sera généré dans : `app/build/outputs/apk/release/`

## 🤝 Contribution

Les contributions sont les bienvenues ! Pour contribuer :

1. Fork le projet
2. Créez une branche (`git checkout -b feature/AmazingFeature`)
3. Committez vos changements (`git commit -m 'Add some AmazingFeature'`)
4. Push vers la branche (`git push origin feature/AmazingFeature`)
5. Ouvrez une Pull Request

## 📄 Licence

Ce projet est sous licence MIT - voir le fichier [LICENSE](LICENSE) pour plus de détails.

## 👨‍💻 Auteur

**Axel Tadjounteu**

## 📝 Changelog

### Version 1.0.0 (2024)
- ✅ Gestion complète des notes (CRUD)
- ✅ Système de thèmes (Clair/Sombre/Système)
- ✅ Page de paramètres avec options avancées
- ✅ Page À propos
- ✅ Persistance des données avec DataStore
- ✅ Interface Material Design 3
- ✅ Architecture MVVM
- ✅ Support Android 5.0+

## 🔮 Fonctionnalités Futures

- [ ] Recherche de notes
- [ ] Catégories/Tags personnalisés
- [ ] Export/Import des notes
- [ ] Widgets
- [ ] Mode hors ligne complet
- [ ] Synchronisation cloud (optionnelle)
- [ ] Notes vocales
- [ ] Choix de polices personnalisées
- [ ] Plus de couleurs de thème

## 🐛 Problèmes Connus

Aucun problème majeur connu. Si vous en trouvez, merci de créer une [issue](https://github.com/votre-username/BlocNote/issues).

## 📞 Support

Pour toute question ou suggestion :
- Créez une [issue](https://github.com/votre-username/BlocNote/issues)
- Envoyez un email à : support@blocnote.com

---

**Développé avec ❤️ en Kotlin et Jetpack Compose**
