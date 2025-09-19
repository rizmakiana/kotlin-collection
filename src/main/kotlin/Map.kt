fun main(){

    // immutable
    val map = mapOf(
        0 to "0",
        1 to "1",
        2 to "2",
        3 to "3",
        4 to "4",
        5 to "5"
    )

    iterate(map);

}

fun <K, V> iterate(map: Map<K, V>) {
    for ((key, value) in map) {
        println("$key -> $value")
    }
    println()
}