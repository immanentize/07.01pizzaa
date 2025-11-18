abstract class PizzaCity(
    val pepperoniPizzaPrice: Double,
    val chickenPizzaPrice: Double,
    val margaritaPizzaPrice: Double,
    val bbqPizzaPrice: Double
) {
    var pepperoniPizzaCount = 0
    var chickenPizzaCount = 0
    var margaritaPizzaCount = 0
    var bbqPizzaCount = 0

    abstract fun pepperoniPizzaSale()
    abstract fun chickenPizzaSale()
    abstract fun margaritaPizzaSale()
    abstract fun bbqPizzaSale()

    fun showStatistics() {
        println("Продано пиццы Пепперони: $pepperoniPizzaCount")
        println("Продано Куриной пиццы: $chickenPizzaCount")
        println("Продано пиццы Маргарита: $margaritaPizzaCount")
        println("Продано пиццы Барбекю: $bbqPizzaCount")

        val money =
            pepperoniPizzaCount * pepperoniPizzaPrice +
                    chickenPizzaCount * chickenPizzaPrice +
                    margaritaPizzaCount * margaritaPizzaPrice +
                    bbqPizzaCount * bbqPizzaPrice

        println("Всего заработано денег: $money рублей")
    }
}