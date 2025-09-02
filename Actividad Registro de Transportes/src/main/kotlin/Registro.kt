fun registrarTransporte(
    tipo: String,
    patente: String,
    peso: Double,
    capacidad: Double
): Result<TransporteCarga> {
    return try {
        val transporte = when (tipo.lowercase()) {
            "camion" -> Camion(patente, peso, capacidad)
            "camioneta" -> Camioneta(patente, peso, capacidad)
            "drone" -> Drone(patente, peso, capacidad)
            else -> throw IllegalArgumentException("No existe ese tipo de transporte")
        }
        Result.success(transporte)
    } catch (e: Exception) {
        Result.failure(e)
    }
}