//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    // *** DEFINICION DE UNA CLASE ***
//    val instanciaFelix = Persona()
////    instanciaFelix.nombre = "Felix Alejandro"
////    instanciaFelix.edad = 32
//
//    instanciaFelix.saludar()


    // *** CONSTRUCTOR PRIMARIO ***
//    val instanciaFelix = Persona("Felix", 32)
//    instanciaFelix.saludar()


    // *** BLOQUE INIT ***
//    val instanciaFelix = Persona("Felix", 32)
//    instanciaFelix.saludar()


    // *** CONSTRUCTOR SECUNDARIO ***
//    val usuario1 = Usuario("Carlos")
//    val usuario2 = Usuario("Marina", 30)
//
//    usuario1.mostrarInfo()
//    usuario2.mostrarInfo()


    // *** METODOS ***
//    val calculadora = Calculdora()
//    println(calculadora.sumar(6, 9))
//    println(calculadora.restar(25, 9))


    // *** ENCAPSULAMIENTO ***
//    val cuentaFelix = CuentaBancaria("Felix")
//    cuentaFelix.mostrarSaldo()
//    cuentaFelix.depositar(50.50)
//
//    cuentaFelix.mostrarSaldo()
//    cuentaFelix.retirar(49.50)
//
//    cuentaFelix.mostrarSaldo()

//    cuentaFelix.saldo = 100000000000000012030012301203.0

}






// *** DEFINICION DE UNA CLASE ***
//class Persona {
//
//    var nombre: String = ""
//    var edad: Int = 0
//
//    fun saludar(){
//        println("Hola mi nombre es $nombre y tengo $edad años")
//    }
//}


// *** CONSTRUCTOR PRIMARIO ***
//class Persona(val nombre: String, var edad: Int){
//    fun saludar(){
//        println("Hola mi nombre es $nombre y tengo $edad años desde la clase 2")
//    }
//}


// *** BLOQUE INIT ***
//class Persona(val nombre: String, var edad: Int) {
//
//    init {
//        println("Hola desde el INIT")
//    }
//
//    fun saludar(){
//        println("Hola mi nombre es $nombre y tengo $edad años desde la clase 3")
//    }
//}


// *** CONSTRUCTOR SECUNDARIO ***

//class Usuario(val nombre: String){
//
//    var edad: Int = 0
//
//    constructor(nombre: String, edad: Int) : this(nombre){
//        this.edad = edad
//    }
//
//    fun mostrarInfo(){
//        println("Usuario: $nombre, edad: $edad")
//    }
//}


// *** METODOS ***
//class Calculdora {
//    fun sumar(a: Int, b: Int): Int{
//        return a + b
//    }
//
//    fun restar(a: Int, b: Int): Int{
//        return a - b
//    }
//}

// *** ENCAPSULAMIENTO ***
//public    -> Accesible desde cualquier parte
//private   -> Accesible solo dentro de la clase
//protected -> Accesible dentro de la clase y sus subclases
//internal  -> Accesible dentro del mismo módulo


//class CuentaBancaria(val titular: String){
//    private var saldo: Double = 0.0
//
//    fun depositar(monto: Double){
//        if(monto > 0) {
//            saldo += monto
//            println("Hola $titular! Te han depositado $monto Bs.")
//        } else {
//            println("Hola $titular! El monto introducido debe ser mayor a cero.")
//        }
//    }
//
//    fun retirar(monto: Double){
//        if((monto > 0) && (monto <= saldo)){
////            saldo = saldo - monto
//            saldo -= monto
//            println("Hola $titular! Haz retirado $monto Bs. y tu saldo actual es de $saldo Bs.")
//        } else {
//            println("Hola $titular! Fondos insufientes o monto inválido")
//        }
//    }
//
//    fun mostrarSaldo(){
//        println("Hola $titular! Saldo actual: $saldo Bs.")
//    }


//}