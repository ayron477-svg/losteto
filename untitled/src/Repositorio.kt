// Repositorio.kt
// Implementado como un 'object' (singleton en memoria) que actúa como almacén simple
object Repositorio {
    // Lista de AFPs (inmutable, datos de ejemplo)
    val afps: List<AFP> = listOf(
        AFP("AFP Capital", 0.1144),
        AFP("AFP Habitat", 0.1099),
        AFP("AFP Modelo", 0.1058)
    )

    // Listas mutables para almacenar Empleados y Liquidaciones
    val empleados: MutableList<Empleado> = mutableListOf()
    val liquidaciones: MutableList<LiquidacionSueldo> = mutableListOf()
}