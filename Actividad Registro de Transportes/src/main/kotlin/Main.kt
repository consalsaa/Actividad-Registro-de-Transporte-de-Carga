fun main() {
    val transportes = mutableListOf<TransporteCarga>()

    val transporte1 = registrarTransporte("Camion", "XH6040", 5000.0, 10000.0)
    val transporte2 = registrarTransporte("Drone", "FZDK77", 50.0, 30.0)

    listOf(transporte1, transporte2).forEach { result ->
        result.fold(
            onSuccess = {
                println("Transporte registrado correctamente::")
                it.mostrarInfo()
                transportes.add(it)
            },
            onFailure = {
                println("No se logro registrar el transporte: ${it.message}")
            }
        )
    }

    println("Total de vehículos registrados:")
    transportes.forEach { it.mostrarInfo() }
}