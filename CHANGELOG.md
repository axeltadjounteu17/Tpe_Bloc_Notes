# Changelog - Bloc Note

## Version 1.0.0 - 20 Novembre 2024

### ✨ Nouvelles fonctionnalités

#### Page À propos
- ✅ **Tous les boutons sont maintenant fonctionnels** :
  - **Politique de confidentialité** : Ouvre un navigateur web (URL personnalisable)
  - **Conditions d'utilisation** : Ouvre un navigateur web (URL personnalisable)
  - **Crédits & Licences** : Affiche un toast avec les informations de crédits
  - **Noter l'application** : Ouvre le Play Store pour noter l'application

#### Page Paramètres
- ✅ **Tous les paramètres sont maintenant interactifs** :
  
  **Section APPARENCE** :
  - **Thème** : Dialogue de sélection avec options (Système par défaut, Clair, Sombre)
  - **Taille du texte** : Dialogue de sélection avec options (Petite, Normale, Grande, Très grande)
  
  **Section GESTION DES NOTES** :
  - **Trier par** : Dialogue de sélection avec options (Date de modification, Date de création, Titre A-Z, Titre Z-A)
  - **Aperçu du contenu** : Switch fonctionnel qui met à jour le sous-titre dynamiquement
  
  **Section DONNÉES** :
  - **Sauvegarde automatique** : Switch fonctionnel qui met à jour le sous-titre dynamiquement
  - **Exporter les notes** : Bouton cliquable avec message toast (fonctionnalité à implémenter)

### 🎨 Améliorations visuelles
- Nouvelle icône d'application personnalisée "Bloc Note"
  - Design moderne avec un bloc-notes et un stylo
  - Arrière-plan sombre avec dégradé
  - Couleurs bleues (#2196F3, #1976D2) cohérentes avec le thème de l'app

### 🔧 Corrections
- Ajout du modificateur `.clickable()` sur tous les éléments interactifs
- Implémentation de callbacks pour tous les boutons et options
- Mise à jour du nom de l'application de "Super Note" à "Bloc Note"
- Ajout de dialogues de sélection avec boutons radio pour les options de paramètres
- Les switches mettent maintenant à jour leurs sous-titres en temps réel

### 📝 Détails techniques
- Utilisation de `LocalContext.current` pour accéder au contexte Android
- Implémentation de `Intent` pour ouvrir des URLs et le Play Store
- Utilisation de `Toast` pour les notifications utilisateur
- Création de composant `SelectionDialog` réutilisable avec `AlertDialog`
- Gestion d'état avec `remember` et `mutableStateOf`

### 🎯 Prochaines étapes suggérées
- Implémenter la fonctionnalité d'export des notes (PDF, TXT, etc.)
- Connecter les paramètres de thème à un système de thème global
- Connecter la taille du texte aux notes
- Implémenter le tri des notes selon l'option sélectionnée
- Ajouter des URLs réelles pour la politique de confidentialité et les conditions d'utilisation
