package TP21

class Calculatrice {
    /**
     * @param a Numérateur.
     * @param b Dénominateur.
     * @return Résultat de la division a / b.
     * @throws ArithmeticException
     * @see calculerSomme
     */
    fun diviser(a: Int, b: Int): Double {
        if (b == 0) throw ArithmeticException("Division par zéro impossible")
        return a.toDouble() / b.toDouble()
    }
    fun calculerSomme(a: Int, b: Int) = a + b
}
fun main() {
    val calc = Calculatrice()
    println(calc.diviser(10, 2))
    println(calc.calculerSomme(5, 3))
}
