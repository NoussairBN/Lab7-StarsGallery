# Lab 7 : Interface Utilisateur Avancée - RecyclerView, Animations & Filtrage

Ce projet est la réalisation du **Lab 7** de programmation Android (Java). 
L'objectif de cette application est de démontrer la maîtrise des composants d'interface utilisateur (UI) avancés, la fluidité des animations et la gestion de bibliothèques tierces.

## Compétences Techniques Validées

* **Animations UI (ViewPropertyAnimator) :** Création d'un écran de démarrage (Splash Screen) asynchrone intégrant des effets fluides de rotation, de mise à l'échelle (scale), de translation et de fondu (alpha).
* **Listes Performantes (RecyclerView) :** Remplacement de la `ListView` classique par un `RecyclerView` couplé au pattern **ViewHolder** pour une optimisation maximale de la mémoire lors du défilement.
* **Chargement Asynchrone (Glide) :** Intégration de l'API Glide pour télécharger et mettre en cache efficacement des images distantes via URL, affichées dans des `CircleImageView`.
* **Recherche Dynamique (SearchView) :** Implémentation de l'interface `Filterable` dans l'Adapter pour permettre une recherche et un filtrage des données en temps réel directement depuis l'ActionBar.
* **Interactions et Popups (AlertDialog) :** Création d'une boîte de dialogue personnalisée "sur-mesure" (layout XML injecté) permettant la modification des objets via un `RatingBar` et la mise à jour dynamique de la liste (`notifyItemChanged`).
* **Intents Implicites (ShareCompat) :** Ajout d'une fonctionnalité de partage native permettant de transmettre des données de l'application vers d'autres applications du système (Messagerie, Mails, etc.).
* **Architecture MVC :** Maintien d'une structure logicielle propre avec des couches métiers (Beans), d'accès aux données (DAO, Singleton Service) et de présentation (Adapter, UI).

## 📹 Démonstration Vidéo
*Aperçu des animations de démarrage, du filtrage en temps réel, et de la mise à jour des évaluations via popup :*



https://github.com/user-attachments/assets/1d638c45-9f44-4f97-a4f9-8d855964b6f3

