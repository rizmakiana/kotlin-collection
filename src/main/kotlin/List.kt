import java.time.Month

fun main(){
    // listOf is immutable
    val numbers = listOf(0,1,2,3,4,5,6,7,8,9)
    iterate(numbers)
    println()

    val months = listOf(
        "January",
        "Febuary",
        "March",
        "April",
        "Mei",
        "Juny",
        "July",
        "August",
        "September",
        "October",
        "November",
        "December"
    )
    iterate(months)

    println("Mutable List")
    // mutable list
    val names = mutableListOf("Zahra", "Hanifa")
    names.add("Mafrianda")

    iterate(names)

    names[2] = "Mafriandi"

    iterate(names)

    names.removeAt(2)
    iterate(names)


}

fun <T> iterate(list: List<T>){
    for (i in list){
        print("$i ")
    }
    println()
}