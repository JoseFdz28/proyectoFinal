fun main(){
    print("Ingresa un número: ")
    val numero : Int = readln().toInt()
    for (i in 1..10)
        println("$numero  $i = ${numero * i}")
}
