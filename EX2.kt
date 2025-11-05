package TP21
/**
 * @property nom Le nom de l'animal.
 * @property age L'âge de l'animal.
 */
open class Animal(val nom: String, val age: Int) {
    /** Retourne le son de l'animal. */
    open fun parler() = "L'animal fait un bruit."
}
/**
 * @property race La race du chien.
 */
class Chien(nom: String, age: Int, val race: String) : Animal(nom, age) {
    override fun parler() = "Woof !"
}

fun main() {
    val chien = Chien("Rex", 3, "Berger Allemand")
    println("${chien.nom} (${chien.race}) : ${chien.parler()}")
}
