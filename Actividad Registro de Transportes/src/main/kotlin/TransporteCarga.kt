abstract class TransporteCarga(
    val patente: String,
    val peso: Double,
    val capacidad: Double
) {
    init {
        require(patente.isNotBlank()) { "La patente no puede quedar en blanco." }
        require(peso > 0) { "El peso debe ser mayor a 0" }
        require(capacidad > 0) { "La capacidad debe ser mayor a 0" }
        require(peso <= capacidad) { "El peso no puede superar la capacidad maxima del vehículo" }
    }

    abstract fun calcularCosto(): Double

    open fun mostrarInfo() {
        println("Patente: $patente \n Peso: $peso \n Capacidad: $capacidad \n Costo: ${calcularCosto()}")
    }
}