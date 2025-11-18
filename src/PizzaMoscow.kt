class PizzaMoscow(
    pepperoniPizzaPrice: Double,
    chickenPizzaPrice: Double,
    margaritaPizzaPrice: Double,
    bbqPizzaPrice: Double
) : PizzaCity(
    pepperoniPizzaPrice,
    chickenPizzaPrice,
    margaritaPizzaPrice,
    bbqPizzaPrice
), CheckPhoto {

    override fun showCheckPhoto() {
        println("Есть фото чека?")
        println("1. Да\n2. Нет")
        if (readln() == "1") println("Вам скидка 50 рублей!")
    }

    override fun pepperoniPizzaSale() {
        pepperoniPizzaCount++
        println("Спасибо за покупку пиццы Пепперони в Москве!")
    }

    override fun chickenPizzaSale() {
        chickenPizzaCount++
        println("Спасибо за покупку Куриной пиццы в Москве!")
    }

    override fun margaritaPizzaSale() {
        margaritaPizzaCount++
        println("Спасибо за покупку пиццы Маргарита в Москве!")
    }

    override fun bbqPizzaSale() {
        bbqPizzaCount++
        println("Спасибо за покупку пиццы Барбекю в Москве!")
    }
}