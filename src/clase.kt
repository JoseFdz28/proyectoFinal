fun main() {
    // *** COMENTARIOS & PRINTS ***

    // println("Hola Mundo!")

    // Esta funcion sirve para imprimir texto en consola
    // This function prints text in console

    /*
    println("Hola Mundo!")
    println("Hola Mundo!")
    println("Hola Mundo!")
    */


    // *** VARIABLES ***
    // val -> valor que no cambia = inmutable o constante ej. PI
    // var -> valor que puede cambiar = mutable
//    val nombre = "Alejandro"
//    var edad = 32
//
//    println(nombre)
//    println(edad)
//
//    edad = 31
//    println(edad)


    // *** TIPOS DE DATOS BASICOS ***

    // Int     -> numeros enteros ej. 25
    // Double  -> numeros decimales ej. 10.5
    // String  -> texto ej. "Hola"
    // Boolean -> verdadero o falso ej. true/false
    // Char    -> un solo caracter ej. 'a'

//    val edad: Int = 32
//    val precio: Double = 19.6
//    val nombre: String = "Renata"
//    val activo: Boolean = true
//    val caracterInicial: Char = 'R'


    // *** INTERPOLACION DE STRINGS ***

//    val nombre: String = "Luis"
//    val edad: Int = 30
//
//    println("Hola, mi nombre es $nombre y tengo $edad años")

//    val precio: Int = 100
//    val descuento: Int = 20
//
//    println("Precio final es de: ${precio - descuento} Bs.")


    // *** OPERADORES ARITMETICOS ***

    // + -> suma
    // - -> resta
    // * -> multiplicacion
    // / -> division
    // % -> módulo

//    val a = 10
//    val b = 3
//
//    println(a + b)
//    println(a - b)
//    println(a * b)
//    println(a / b)
//    println(a % b)



    // *** OPERADORES DE COMPARACIÓN ***

    // >  mayor que
    // <  menor que
    // >= mayor o igual
    // <= menor o igual
    // == igual
    // != diferente de

//    val edad = 18
//
//    println(edad > 18)
//    println(edad < 18)
//    println(edad >= 18)
//    println(edad <= 18)
//    println(edad == 18)
//    println(edad != 18)


    // *** OPERADORES LOGICOS ***

    // && -> Y lógico, AND
    // || -> O lógico, OR
    // !  -> negación, NOT

//    val tieneEntrada: Boolean = true
//    val esMayorDeEdad: Boolean = false
//
//    println(tieneEntrada && esMayorDeEdad)
//    println(tieneEntrada || esMayorDeEdad)
//    println(!tieneEntrada)


    // *** LEER DATOS DE LA CONSOLA ***
    print("Ingresa tu nombre: ")
    val nombre: String = readln()

    print("Ingresa tu edad: ")
    val edad: Int = readln().toInt()

    println("Hola, mi nombre es $nombre, y tengo ${edad + 5} años!")







}