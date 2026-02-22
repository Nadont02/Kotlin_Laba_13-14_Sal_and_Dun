//fun main() {
//    displayMessage(::morning)
//    displayMessage(::evening)
//}
//
//fun displayMessage(mes: () -> Unit) {
//    mes()
//}
//
//fun morning() {
//    println("Good Morning")
//}
//
//fun evening() {
//    println("Good Evening")
//}

//fun main() {
//    action(5, 3, ::sum)
//    action(5, 3, ::multiply)
//    action(5, 3, ::subtract)
//}
//
//fun action(n1: Int, n2: Int, op: (Int, Int)-> Int){
//    val result = op(n1, n2)
//    println(result)
//}
//
//fun sum(a: Int, b: Int): Int{
//    return a + b
//}
//
//fun subtract(a: Int, b: Int): Int{
//    return a - b
//}
//
//fun multiply(a: Int, b: Int): Int{
//    return a * b
//}
//
//fun selectAction(key: Int): (Int, Int) -> Int{
//    return when(key){
//        1 -> ::sum
//        2 -> ::subtract
//        3 -> ::multiply
//        else -> :: empty
//    }
//}
//fun empty (a: Int, b: Int): Int{
//    return 0
//}
//fun sum (a: Int, b: Int): Int{
//    return a + b
//}
//fun subtract (a: Int, b: Int): Int{
//    return a - b
//}
//fun multiply (a: Int, b: Int): Int{
//    return a * b
//}
//
//fun main() {
//    val action1 = selectAction(1)
//    println(action1(8,5))
//
//    val action2 = selectAction(2)
//    println(action2(8,5))
//}

class Cookie(
    val name: String,
    val softBaked: Boolean,
    val hasFilling: Boolean,
    val price: Double
)

val cookies = listOf(
    Cookie(
        name = "Печенье с шоколадом",
        softBaked = false,
        hasFilling = false,
        price = 1.69
    ),
    Cookie(
        name = "Нуга ореховая",
        softBaked = true,
        hasFilling = false,
        price = 1.49
    ),
    Cookie(
        name = "Ванильный крем",
        softBaked = false,
        hasFilling = true,
        price = 1.59
    ),
    Cookie(
        name = "Шоколадно-арахисовое масло",
        softBaked = false,
        hasFilling = true,
        price = 1.49
    ),
    Cookie(
        name = "Сникерс",
        softBaked = true,
        hasFilling = false,
        price = 1.39
    ),
    Cookie(
        name = "Черничный пирог",
        softBaked = true,
        hasFilling = true,
        price = 1.79
    ),
    Cookie(
        name = "Сахар и посыпка",
        softBaked = false,
        hasFilling = false,
        price = 1.39
    )
)
//fun main(){
//    cookies.forEach {
//        println("Пункт меню: ${it.name}")
//    }
//}

//fun main() {
//val fullMenu = cookies.map {
//    "${it.name} - $${it.price}" }
//    println("Полное меню:")
//    fullMenu.forEach {
//        println(it)
//    }
//}
//fun main() {
//    val softBakedMenu = cookies.filter {
//        it.softBaked
//    }
//    println("Мягкое печенье:")
//    softBakedMenu.forEach {
//        println("${it.name} - $${it.price}")
//    }
//}

//fun main() {
//    val groupedMenu = cookies.groupBy { it.softBaked }
//
//    val softBakedMenu = groupedMenu.getOrDefault(true, emptyList())
//    val crunchyMenu = groupedMenu.getOrDefault(false, emptyList())
//
//    println("Soft cookies:")
//    softBakedMenu.forEach { cookie ->
//        println("${cookie.name} - $${cookie.price}")
//    }
//
//    println("Crunchy cookies:")
//    crunchyMenu.forEach { cookie ->
//        println("${cookie.name} - $${cookie.price}")
//    }
//}

//fun main() {
//    val totalPrice = cookies.fold(0.0) {total, cookie ->
//        total + cookie.price
//    }
//    println("Total price : $${totalPrice}")
//}

fun main() {
    val alphabeticalMenu = cookies.sortedBy { it.name }
    println("Меню в алфавитном порядке:")
    alphabeticalMenu.forEach {
        println(it.name)
    }
}