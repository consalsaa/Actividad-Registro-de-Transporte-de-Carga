class Drone(
    patente: String,
    peso: Double,
    capacidad: Double
) :
    TransporteCarga(patente, peso, capacidad) {
    override fun calcularCosto(): Double {
        return peso * 200.0}

    override fun mostrarInfo() {
        println("Patente: $patente \n Peso: $peso \n Capacidad: $capacidad \n Costo: ${calcularCosto()}")
    }
}