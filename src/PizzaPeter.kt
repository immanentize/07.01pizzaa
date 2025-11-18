class PizzaPeter(
    pepperoniPizzaPrice: Double,
    chickenPizzaPrice: Double,
    margaritaPizzaPrice: Double,
    bbqPizzaPrice: Double
) : PizzaCity(
    pepperoniPizzaPrice,
    chickenPizzaPrice,
    margaritaPizzaPrice,
    bbqPizzaPrice
), Drink {

    override fun drinkSale() {
        println("Хотите кофе к пицце?")
        println("1. Да\n2. Нет")
        if (readln() == "1") println("С вас 200 рублей")
    }

    override fun pepperoniPizzaSale() {
        pepperoniPizzaCount++
        println("Спасибо за покупку пиццы Пепперони в Санкт-Петербурге!")
    }

    override fun chickenPizzaSale() {
        chickenPizzaCount++
        println("Спасибо за покупку Куриной пиццы в Санкт-Петербурге!")
    }

    override fun margaritaPizzaSale() {
        margaritaPizzaCount++
        println("Спасибо за покупку пиццы Маргарита в Санкт-Петербурге!")
    }

    override fun bbqPizzaSale() {
        bbqPizzaCount++
        println("Спасибо за покупку пиццы Барбекю в Санкт-Петербурге!")
    }
}