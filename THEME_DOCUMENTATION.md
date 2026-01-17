# 🎨 Système de Changement de Thème - BlocNote

## ✅ Fonctionnalité Implémentée

L'application **BlocNote** dispose maintenant d'un **système de changement de thème entièrement fonctionnel** qui permet aux utilisateurs de choisir entre trois options de thème dans la page des paramètres :

### 📱 Options de Thème Disponibles

1. **Système par défaut** - Suit automatiquement le thème du système (clair/sombre)
2. **Clair** - Force le thème clair
3. **Sombre** - Force le thème sombre

## 🔧 Architecture Technique

### 1. **Gestion des Préférences** (`PreferencesManager.kt`)
- Utilise **DataStore** pour stocker les préférences utilisateur de manière persistante
- Expose un `themeFlow` pour observer les changements de thème en temps réel
- Méthode `setTheme(theme: String)` pour sauvegarder le choix de l'utilisateur

### 2. **ViewModel** (`SettingsViewModel.kt`)
- Gère l'état du thème sélectionné via `StateFlow`
- Permet de modifier le thème via la méthode `setTheme()`
- Synchronise automatiquement les changements entre l'interface et le stockage

### 3. **Application du Thème** (`Theme.kt`)
- Lit la préférence de thème depuis DataStore
- Applique dynamiquement le thème approprié (clair/sombre)
- Supporte les couleurs dynamiques Android 12+ (optionnel)
- Met à jour automatiquement la barre de status

### 4. **Interface Utilisateur** (`SettingsScreen.kt`)
- Section "APPARENCE" avec option "Thème"
- Dialogue de sélection avec boutons radio
- Affiche le thème actuellement sélectionné
- Changement instantané du thème

## 🎨 Adaptation Automatique de l'Interface

**Tous les écrans et composants** ont été mis à jour pour utiliser `MaterialTheme.colorScheme` au lieu de couleurs hardcodées :

### Écrans Mis à Jour :
- ✅ `HomeScreen.kt` - Page d'accueil avec liste des notes
- ✅ `SettingsScreen.kt` - Page de paramètres
- ✅ `EditNoteScreen.kt` - Éditeur de notes
- ✅ `AboutScreen.kt` - Page à propos

### Composants Mis à Jour :
- ✅ `SuperNoteTopBar.kt` - Barre de titre
- ✅ `NoteItem.kt` - Carte de note
- ✅ Tous les dialogues et boutons

## 🎯 Utilisation

### Pour l'Utilisateur :
1. Ouvrir l'application **BlocNote**
2. Cliquer sur l'icône ⚙️ **Paramètres** dans la barre de titre
3. Dans la section "APPARENCE", cliquer sur **"Thème"**
4. Choisir parmi :
   - **Système par défaut** (recommandé)
   - **Clair**
   - **Sombre**
5. Le thème change **instantanément** dans toute l'application

### Pour le Développeur :
```kotlin
// Dans n'importe quel composable, utilisez MaterialTheme.colorScheme
Text(
    text = "Mon texte",
    color = MaterialTheme.colorScheme.onSurface  // S'adapte automatiquement au thème
)

Card(
    colors = CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.surface
    )
) { /* ... */ }
```

## 🌈 Palettes de Couleurs

### Thème Sombre (par défaut)
- **Background**: `#0D1117` - Noir profond
- **Surface**: `#161B22` - Gris foncé
- **Primary**: `#2F81F7` - Bleu vibrant
- **On Surface**: `#FFFFFF` - Blanc

### Thème Clair
- **Background**: `#F6F8FA` - Gris très clair
- **Surface**: `#FFFFFF` - Blanc pur
- **Primary**: `#0969DA` - Bleu GitHub
- **On Surface**: `#1F2328` - Noir texte

## 📦 Fichiers Modifiés

### Fichiers de Configuration :
- `PreferencesManager.kt` - Gestion des préférences
- `SettingsViewModel.kt` - ViewModel pour les paramètres
- `Theme.kt` - Application du thème
- `Color.kt` - Définition des couleurs

### Fichiers d'Interface :
- `MainActivity.kt` - Point d'entrée
- `HomeScreen.kt` - Écran d'accueil
- `SettingsScreen.kt` - Écran de paramètres
- `EditNoteScreen.kt` - Écran d'édition
- `AboutScreen.kt` - Écran à propos
- `SuperNoteTopBar.kt` - Composant barre de titre
- `NoteItem.kt` - Composant carte de note

## ✨ Avantages

1. **Persistance** - Le choix de thème est sauvegardé et restauré au redémarrage
2. **Réactivité** - Changement instantané sans redémarrage de l'app
3. **Cohérence** - Tous les écrans s'adaptent automatiquement
4. **Accessibilité** - Support du thème système pour les préférences utilisateur
5. **Maintenabilité** - Code centralisé et facile à maintenir

## 🚀 Compilation

Le projet compile avec succès :
```bash
./gradlew assembleDebug
# BUILD SUCCESSFUL ✅
```

## 📝 Notes Techniques

- Utilise **Jetpack Compose Material 3**
- Stockage avec **DataStore Preferences**
- Architecture **MVVM** (Model-View-ViewModel)
- Support **Android 5.0+** (API 21+)
- Couleurs dynamiques activables sur **Android 12+**

---

**L'application est maintenant prête avec un système de thèmes complet et fonctionnel ! 🎉**
