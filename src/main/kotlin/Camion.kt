class Camion(

    patente: String,
    peso: Double,
    capacidad: Double) :

    TransporteCarga(patente, peso, capacidad) {
    override fun calcularCostoEnvio(): Double {
        return (peso * 0.8) + (capacidad * 0.1)
    }

    override fun mostrarInfo() {
        super.mostrarInfo()
        println("Tipo: Camión | Costo de Envío: $${calcularCostoEnvio()}")
    }
}
