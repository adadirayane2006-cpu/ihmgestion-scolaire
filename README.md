# 🎓 EcoleManager — Système de Gestion Scolaire JavaFX

## Description
Application JavaFX professionnelle de gestion scolaire utilisant les interfaces Java (POO).

---

## Structure du Projet

```
GestionScolaire/
│
├── pom.xml                                  ← Configuration Maven
│
└── src/main/java/com/ecole/
    │
    ├── MainApp.java                         ← Point d'entrée
    │
    ├── interfaces/
    │   ├── IPersonne.java                   ← Interface : identité d'une personne
    │   ├── IEvaluable.java                  ← Interface : calcul de notes/moyennes
    │   ├── IGerable.java                    ← Interface générique CRUD
    │   └── IExportable.java                 ← Interface : export de données
    │
    ├── models/
    │   ├── Personne.java                    ← Classe abstraite (implémente IPersonne)
    │   ├── Etudiant.java                    ← implémente IEvaluable + IExportable
    │   ├── Professeur.java                  ← étend Personne
    │   ├── Matiere.java                     ← Matière / module
    │   └── Note.java                        ← Note d'un étudiant
    │
    ├── controllers/
    │   └── MainController.java              ← Contrôleur JavaFX principal
    │
    └── utils/
        └── DataStore.java                   ← Gestionnaire de données en mémoire

└── src/main/resources/com/ecole/css/
    └── style.css                            ← Feuille de style CSS JavaFX
```

---

## Interfaces Java utilisées

| Interface     | Méthodes clés                                         | Implémentée par |
|---------------|-------------------------------------------------------|-----------------|
| `IPersonne`   | `getId()`, `getNomComplet()`, `afficherInfo()`        | `Personne` (abstract) |
| `IEvaluable`  | `calculerMoyenne()`, `getMention()`, `estAdmis()`     | `Etudiant` |
| `IExportable` | `exporterCSV()`, `exporterTXT()`, `afficherBulletin()`| `Etudiant` |
| `IGerable<T>` | `ajouter()`, `modifier()`, `supprimer()`, `rechercher()` | `DataStore` |

---

## Fonctionnalités

- ✅ **Tableau de bord** avec statistiques et graphiques (BarChart + PieChart)
- ✅ **Gestion des étudiants** — CRUD complet + recherche dynamique
- ✅ **Gestion des professeurs** — CRUD complet
- ✅ **Gestion des matières** — lien avec professeurs
- ✅ **Saisie des notes** — par étudiant et matière
- ✅ **Bulletins de notes** — affichage + export CSV
- ✅ **Calcul automatique** — moyenne, mention, résultat

---

## Prérequis

- Java JDK 17 ou supérieur
- Maven 3.6+
- JavaFX 21 (téléchargé automatiquement via Maven)

---

## Lancer le projet

### Avec Maven (recommandé)
```bash
cd GestionScolaire
mvn javafx:run
```

### Avec IntelliJ IDEA
1. Ouvrir le projet → File > Open > dossier `GestionScolaire`
2. Attendre que Maven télécharge les dépendances
3. Run → `MainApp.java`

### Avec Eclipse
1. File > Import > Maven > Existing Maven Projects
2. Sélectionner le dossier `GestionScolaire`
3. Run As > Java Application > `MainApp`

---

## Diagramme UML (résumé)

```
         ┌──────────────┐
         │  <<interface>>│
         │   IPersonne   │
         └──────┬───────┘
                │ implémente
         ┌──────┴───────┐
         │   Personne   │ (abstract)
         └──────┬───────┘
        ┌───────┴────────┐
        │                │
   ┌────┴─────┐    ┌─────┴──────┐
   │  Etudiant │    │ Professeur │
   │           │    └────────────┘
   │ implements│
   │ IEvaluable│
   │ IExportable│
   └───────────┘

   IGerable<T>  →  utilisée par DataStore
```

---

## Auteur
Projet réalisé dans le cadre du Mini-Projet IHM — Mars 2026
