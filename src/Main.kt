import kotlin.system.exitProcess

fun main() {

    val pizzaPeter = PizzaPeter(
        pepperoniPizzaPrice = 169.0,
        chickenPizzaPrice = 199.0,
        margaritaPizzaPrice = 159.0,
        bbqPizzaPrice = 189.0
    )

    val pizzaMoscow = PizzaMoscow(
        pepperoniPizzaPrice = 189.0,
        chickenPizzaPrice = 219.0,
        margaritaPizzaPrice = 179.0,
        bbqPizzaPrice = 209.0
    )

    var currentPizzaCity: PizzaCity

    while (true) {
        println("Добрый день! Выберите город")
        println("1. Москва\n2. Санкт-Петербург\n0. Выход из программы")

        currentPizzaCity = when (readln()) {
            "1" -> pizzaMoscow
            "2" -> pizzaPeter
            "0" -> break
            else -> {
                println("ERROR")
                continue
            }
        }

        println("Выберите пиццу:")
        println(
            "1. Пепперони\n" +
                    "2. Куриная\n" +
                    "3. Маргарита\n" +
                    "4. Барбекю\n" +
                    "0. Показать статистику"
        )

        selectPizza(currentPizzaCity)
    }
}

private fun selectPizza(currentPizzaCity: PizzaCity) {
    when (readln()) {
        "1" -> {
            currentPizzaCity.pepperoniPizzaSale()
            selectAddService(currentPizzaCity)
        }
        "2" -> {
            currentPizzaCity.chickenPizzaSale()
            selectAddService(currentPizzaCity)
        }
        "3" -> {
            currentPizzaCity.margaritaPizzaSale()
            selectAddService(currentPizzaCity)
        }
        "4" -> {
            currentPizzaCity.bbqPizzaSale()
            selectAddService(currentPizzaCity)
        }
        "0" -> currentPizzaCity.showStatistics()
        else -> {
            println("ERROR")
            exitProcess(1)
        }
    }
}

fun selectAddService(currentPizzaCity: PizzaCity) {
    when (currentPizzaCity) {
        is CheckPhoto -> currentPizzaCity.showCheckPhoto()
        is Drink -> currentPizzaCity.drinkSale()
    }
}