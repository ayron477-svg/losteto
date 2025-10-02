// ConsoleUtils.kt
// Implementación mínima para gestionar las entradas de consola [cite: 42]
object ConsoleUtils {

    fun leerLineaNoVacia(prompt: String): String {
        var input: String?
        do {
            print(prompt)
            input = readLine()?.trim()
        } while (input.isNullOrBlank())
        return input
    }

    fun leerDouble(prompt: String): Double {
        var valor: Double?
        do {
            val input = leerLineaNoVacia(prompt)
            valor = input.toDoubleOrNull()
            if (valor == null) {
                println("Error: Ingrese un número válido.")
            }
        } while (valor == null)
        return valor
    }

    fun leerInt(prompt: String): Int {
        var valor: Int?
        do {
            val input = leerLineaNoVacia(prompt)
            valor = input.toIntOrNull()
            if (valor == null) {
                println("Error: Ingrese un número entero válido.")
            }
        } while (valor == null)
        return valor
    }

    fun pause() {
        print("\nPresione ENTER para continuar...")
        readLine()
    }

    // Formatea el monto para mostrarlo con dos decimales y un signo de moneda (simulado) [cite: 47]
    fun formatearMonto(monto: Double): String {
        return "$${"%.2f".format(monto)}"
    }
}