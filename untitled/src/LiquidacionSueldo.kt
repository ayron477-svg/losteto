// LiquidacionSueldo.kt
// Implementa la clase Liquidacion Sueldo
data class LiquidacionSueldo(
    val periodo: String, // "YYYY-MM"
    val empleado: Empleado,
    val imponible: Double,
    val noImponible: Double,

    // Descuentos
    val descAfp: Double, // Descuento AFP según tasa
    val descSalud: Double, // Descuento Salud 7%
    val descCesantia: Double, // Seguro de Cesantía 0,6%

    val totalDescuentos: Double,
    val sueldoLiquido: Double // Sueldo líquido resultante
) {
    fun resumen(): String {
        // Uso de ConsoleUtils para formatear montos (simulado aquí para evitar errores)
        val resumen = StringBuilder()
        resumen.append("--- Liquidación de ${empleado.nombre} (${empleado.rut}) - Periodo: $periodo ---\n")
        resumen.append("Sueldo Base: ${ConsoleUtils.formatearMonto(empleado.sueldoBase)}\n")
        resumen.append("Bonos Imponibles: ${ConsoleUtils.formatearMonto(empleado.bonosImponibles)}\n")
        resumen.append("Bonos No Imponibles: ${ConsoleUtils.formatearMonto(empleado.bonosNoImponibles)}\n")
        resumen.append("--------------------------------------------------\n")
        resumen.append("Sueldo Imponible: ${ConsoleUtils.formatearMonto(imponible)}\n")
        resumen.append("Descuentos:\n")
        resumen.append("  AFP (${empleado.afp.tasa * 100}%): ${ConsoleUtils.formatearMonto(descAfp)}\n")
        resumen.append("  Salud (7%): ${ConsoleUtils.formatearMonto(descSalud)}\n")
        resumen.append("  Seguro Cesantía (0.6%): ${ConsoleUtils.formatearMonto(descCesantia)}\n")
        resumen.append("Total Descuentos: ${ConsoleUtils.formatearMonto(totalDescuentos)}\n")
        resumen.append("--------------------------------------------------\n")
        resumen.append("SUELDO LÍQUIDO: ${ConsoleUtils.formatearMonto(sueldoLiquido)}\n")
        return resumen.toString()
    }

    companion object {
        const val TASA_SALUD = 0.07 // 7%
        const val TASA_CESANTIA = 0.006 // 0.6%


        fun calcular(periodo: String, empleado: Empleado): LiquidacionSueldo {
            val imponible = empleado.sueldoImponible()
            val noImponible = empleado.bonosNoImponibles

            val descAfp = imponible * empleado.afp.tasa //
            val descSalud = imponible * TASA_SALUD //
            val descCesantia = imponible * TASA_CESANTIA //

            val totalDescuentos = descAfp + descSalud + descCesantia
            // Líquido = Imponible - Descuentos + NoImponible
            val sueldoLiquido = imponible - totalDescuentos + noImponible

            return LiquidacionSueldo(
                periodo = periodo,
                empleado = empleado,
                imponible = imponible,
                noImponible = noImponible,
                descAfp = descAfp,
                descSalud = descSalud,
                descCesantia = descCesantia,
                totalDescuentos = totalDescuentos,
                sueldoLiquido = sueldoLiquido
            )
        }
    }
}