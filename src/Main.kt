fun main() {
    // *** PRESENTACION ***
    println("EJERCICIO 1 PRESENTACION")
    print("Ingresa tu nombre: ")
    val nombre: String = readln()

    print("Ingresa tu edad: ")
    val edad: Int = readln().toInt()

    print("Ingresa la ciudad de donde eres: ")
    val ciudad: String = readln()

    println("Hola, mi nombre es $nombre, tengo $edad años y soy de la ciudad de $ciudad")

    // *** CALCULADORA***
    println("EJERCICIO 2 CALCULADORA")
    print("Ingresa el número 1: ")
    val num1: Int = readln().toInt()

    print("Ingresa el número  2: ")
    val num2: Int = readln().toInt()
    println("La suma entre a y b es: ${num1 + num2}")
    println("La resta entre a y b es: ${num1 - num2}")
    println("La multiplicacion entre a y b es: ${num1 * num2}")
    println("La Divison de a y b es: ${num1 / num2}")
    println("El modulo de a y b es: ${num1 % num2}")

    //MAYOR DE EDAD IF
    //  print("Ingresa tu edad")
    // val edad: Int =readln().toInt()
    // if (edad >= 18){
    //   println("Eres mayor de edad")
    // } else{
    //   println("Eres menor de edad")
    //  }

}