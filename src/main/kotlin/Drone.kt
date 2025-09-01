class Drone(

    patente: String,
    peso: Double,
    capacidad: Double) :

    TransporteCarga(patente, peso, capacidad) {
    override fun calcularCostoEnvio(): Double {
        return peso * 2.0
    }

    override fun mostrarInfo() {
        super.mostrarInfo()
        println("Tipo: Drone | Costo de Envío: $${calcularCostoEnvio()}")
    }
}
