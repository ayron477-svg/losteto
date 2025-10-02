// Empleado.kt
// Implementa la clase Empleado
data class Empleado(
    val rut: String,
    val nombre: String,
    val sueldoBase: Double,
    val afp: AFP, // Asociación
    val direccion: Direccion, // Composición
    val bonosImponibles: Double = 0.0, // Default 0.0
    val bonosNoImponibles: Double = 0.0 // Default 0.0
) {
    // Calcula el sueldo imponible
    fun sueldoImponible(): Double {
        return sueldoBase + bonosImponibles //
    }
}