package TP21

/**
 * @property marque La marque de la voiture (ex : Toyota, BMW).
 * @property modele Le modèle de la voiture (ex : Corolla, X5).
 */
class Voiture(val marque: String, val modele: String)

fun main() {
    val voiture1 = Voiture("Toyota", "Corolla")
    println("Marque : ${voiture1.marque}, Modèle : ${voiture1.modele}")
}



