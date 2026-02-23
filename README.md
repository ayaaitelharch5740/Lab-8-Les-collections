# Lab 8 — Les collections

## 📚 Cours
 Fondamentaux de la programmation en Kotlin

---

## 🎯 Objectif général

À la fin de ce lab, il sera possible de :
- créer une liste d’objets (List<Comment>)
- créer un ensemble d’identifiants bloqués (Set<Int>)
- créer une map de relations (Map<Int, String>)
- parcourir une liste avec for
- tester l’appartenance avec in / !in
- récupérer une valeur dans une map via map[key] (valeur nullable)
- utiliser l’opérateur Elvis ?: pour fournir une valeur par défaut

---

## ⚙️ Contexte (scénario)
Un forum contient un post (un seul post pour l’exercice).
Des membres publient des commentaires. L’auteur du post peut :

- bloquer certains utilisateurs (leurs commentaires ne doivent pas s’afficher),
- afficher le type de relation entre lui et l’auteur du commentaire (friend, work colleague, etc.),
- afficher unknown si aucune relation n’est définie.
---

## 💻Résultat attendu (format d’affichage)
Pour chaque commentaire non bloqué, afficher :

Comment {message} from {relation}

Exemple :

Comment Nice code from Friend
Comment Hello everyone : from unknown

---

## ▶️ Exemple d'exécution

![Execution](1.PNG)





