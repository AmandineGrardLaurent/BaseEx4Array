# 📘 Gestion des Notes — Projet Java

## 🧩 Description

Ce projet Java propose deux classes principales :

- **`ArrayUtils`** : contient des méthodes utilitaires pour traiter des tableaux de notes (calcul du minimum, maximum et moyenne).  
- **`Professor`** : permet à un professeur d’enregistrer des élèves, leurs notes, d’afficher leurs moyennes, et de trier la liste des élèves.

Ce programme est conçu pour être exécuté en console et illustrer la manipulation de collections Java (`ArrayList`, `HashMap`, `Arrays`) ainsi que l’utilisation de **Streams**.

---

## 📁 Structure du projet

src/
├── ArrayUtils.java
└── Professor.java


---

## ⚙️ Fonctionnalités

### 🧮 Classe `ArrayUtils`

| Méthode | Description |
|----------|--------------|
| `getMinGrade(int[] arrayNumbers)` | Retourne la note minimale d’un tableau d’entiers. |
| `getMaxGrade(int[] arrayNumbers)` | Retourne la note maximale d’un tableau d’entiers. |
| `getAverageGrade(ArrayList<Integer> arrayNumbers)` | Calcule et retourne la moyenne des notes d’un élève. |

---

### 👨‍🏫 Classe `Professor`

| Méthode | Description |
|----------|--------------|
| `getStudentIdentity(Scanner scan, String prompt)` | Demande et récupère le prénom ou nom d’un élève. |
| `getStudentGrades(Scanner scan)` | Récupère les notes saisies par le professeur pour un élève. |
| `arrayStringToListInt(String[] arrayListString)` | Convertit un tableau de chaînes en liste d’entiers. |
| `sortStudentsByName(Map<String, ArrayList<Integer>> allStudents, String prompt)` | Trie les élèves par ordre alphabétique croissant ou décroissant. |

---

## 💡 Exemple d’exécution

```yaml
Avez-vous un élève à enregistrer ?
oui
Prénom de l'élève :
Alice
Nom de l'élève :
Durand
Saisissez les notes de l'élèves :
12 15 9 17
Les notes de Alice Durand sont : [12, 15, 9, 17]
La moyenne de Alice Durand est : 13.25
Avez-vous un élève à enregistrer ?
non
Voici la liste de vos élèves par ordre croissant :
Alice Durand
Voici la liste de vos élèves par ordre décroissant :
Alice Durand
```


---

## 🧠 Concepts utilisés

- **Collections Java** (`ArrayList`, `HashMap`, `Map`)  
- **Flux de données (`Streams`)** pour le calcul du min, max et moyenne  
- **Gestion de l’entrée utilisateur** via `Scanner`  
- **Tri avec `Collections.sort()` et `Collections.reverse()`**

---

## 🚀 Exécution

### Prérequis
- Java 8 ou supérieur installé (`java -version` pour vérifier)

### Compilation et exécution
Depuis le dossier contenant les fichiers :
```bash
javac ArrayUtils.java Professor.java
java Professor
```
---

## 🛠️ Améliorations possibles

Validation des entrées utilisateur (empêcher la saisie de texte non numérique pour les notes).

Calcul global de la moyenne de la classe.

