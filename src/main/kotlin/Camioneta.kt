class Camioneta(

    patente: String,
    peso: Double,
    capacidad: Double) :

    TransporteCarga(patente, peso, capacidad) {
    override fun calcularCostoEnvio(): Double {
        return (peso * 0.5) + 50
    }

    override fun mostrarInfo() {
        super.mostrarInfo()
        println("Tipo: Camioneta | Costo de Envío: $${calcularCostoEnvio()}")
    }
}
