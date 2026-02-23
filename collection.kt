// Étape 1 – Définir la classe Commentaire
class Commentaire(
    val userId: Int,
    val texte: String
)

fun main() {

    // Étape 2 – Liste des commentaires
    val listeCommentaires: List<Commentaire> = listOf(
        Commentaire(5241, "Nice code"),
        Commentaire(6624, "Like it"),
        Commentaire(5224, "What’s going on?"),
        Commentaire(9001, "Check out my website"),
        Commentaire(8818, "Hello everyone :)")
    )

    // Étape 3 – Identifiants d'utilisateurs bloqués
    val bloqueIds: Set<Int> = setOf(5224, 9001)

    // Étape 4 – Relations entre utilisateurs
    val relationUtilisateur: Map<Int, String> = mapOf(
        5241 to "Friend",
        6624 to "Work Colleague"
    )

    // Étape 5 – Filtrer et afficher les commentaires
    for (com in listeCommentaires) {
        if (com.userId !in bloqueIds) {

            // Récupérer la relation ou "unknown" si absente
            val rel = relationUtilisateur[com.userId] ?: "unknown"

            println("Commentaire '${com.texte}' de $rel")
        }
    }
}