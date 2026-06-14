fun main() {
val instanciaProducto = Producto("Jose", 20.00, 200)
    println("INFORMACION INICIAL PRODUCTO")
    instanciaProducto.informacion()
    println("INFORMACION VENTA PRODUCTO")
    instanciaProducto.vender(2000)
    println("INFORMACION FINAL PRODUCTO")
    instanciaProducto.informacion()
}
class Producto(val nombre : String, val precio : Double, var stock : Int){

    fun vender(cantidad : Int){
    if (stock >= cantidad){
        stock = stock - cantidad
        println("Cantidad vendida $cantidad , Total a pagar ${cantidad + precio} bs.")
    } else{
        println("No tiene sufienciente stock")
    }
    }

    fun informacion(){
        println("Producto: $nombre, Precio: $stock, Stock: $stock")
    }
}
