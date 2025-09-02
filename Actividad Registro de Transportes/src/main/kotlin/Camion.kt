class Camion(
    patente: String,
    peso: Double,
    capacidad: Double
) :
    TransporteCarga(patente, peso, capacidad) {
    override fun calcularCosto(): Double {
        return peso * 100.0
    }

    override fun mostrarInfo() {
        println("Patente: $patente \n Peso: $peso \n Capacidad: $capacidad \n Costo: ${calcularCosto()}")
    }
}