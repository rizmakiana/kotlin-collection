fun main(){
    // immutable
    val numbers = setOf<Number>(0, 1, 2, 3, 4, 5, 0, 1, 2, 3, 4)
    iterate(numbers)

    val cars = setOf<String>("Toyota", "Audi", "BMW", "Toyota")
    iterate(cars)

    //mutable
    val shapes = mutableSetOf("Circle", "Rectangle")
    iterate(shapes)

    shapes.add("Triangle")
    shapes.add("Circle")
    iterate(shapes)

    shapes.remove("Circle")
    iterate(shapes)
}

fun <E> iterate(set: Set<E>){
    for (i in set){
        print("$i ")
    }
    println()
}