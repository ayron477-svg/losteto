// Main.kt
import java.time.YearMonth // Para manejar el periodo "YYYY-MM"

fun main() {
    println("--- Sistema de Gestión de Nómina UCM ---")

    // Inicializa datos de ejemplo para la Prueba Completa (Ejercicio 4)
    inicializarDatos()

    var opcion: Int
    do {
        mostrarMenu()
        opcion = ConsoleUtils.leerInt("Seleccione una opción: ")

        when (opcion) {
            1 -> listarEmpleados() // a. Listar empleados
            2 -> agregarEmpleado() // b. Agregar empleado
            3 -> generarLiquidacionPorRut() // c. Generar liquidación por RUT
            4 -> listarLiquidaciones() // d. Listar liquidaciones
            5 -> filtrarYOrdenarEmpleados() // e. Filtrar por AFP y Ordenar (Ejercicio 3)
            6 -> eliminarEmpleado() // f. Eliminar empleado
            0 -> println("Saliendo del sistema...")
            else -> println("Opción no válida. Intente de nuevo.")
        }
        if (opcion != 0) {
            ConsoleUtils.pause()
        }
    } while (opcion != 0)
}

fun mostrarMenu() {
    println("\n--- MENÚ PRINCIPAL ---")
    // Implementa el menú de consola
    println("1. Listar empleados")
    println("2. Agregar empleado")
    println("3. Generar liquidación por RUT")
    println("4. Listar liquidaciones")
    println("5. Filtrar empleados por AFP y ordenar por Sueldo Líquido")
    println("6. Eliminar empleado")
    println("0. Salir")
}

// Implementación del Ejercicio 4: Crear 3 empleados y generar sus liquidaciones
fun inicializarDatos() {
    if (Repositorio.empleados.isEmpty()) {
        val afpCapital = Repositorio.afps.find { it.nombre == "AFP Capital" }!!
        val afpHabitat = Repositorio.afps.find { it.nombre == "AFP Habitat" }!!
        val afpModelo = Repositorio.afps.find { it.nombre == "AFP Modelo" }!!

        Repositorio.empleados.add(Empleado("11111111-1", "Ana Torres", 750000.0, afpCapital, Direccion("Calle A", 101, "Talca", "Maule"), bonosImponibles = 50000.0))
        Repositorio.empleados.add(Empleado("22222222-2", "Beto Cruz", 1200000.0, afpHabitat, Direccion("Avenida B", 202, "Santiago", "Metropolitana"), bonosImponibles = 100000.0, bonosNoImponibles = 50000.0))
        Repositorio.empleados.add(Empleado("33333333-3", "Carlos Díaz", 500000.0, afpModelo, Direccion("Pasaje C", 303, "Linares", "Maule")))

        val periodo = YearMonth.now().toString()
        var totalDescuentosNomina = 0.0

        Repositorio.empleados.forEach { emp ->
            val liq = LiquidacionSueldo.calcular(periodo, emp)
            Repositorio.liquidaciones.add(liq)
            totalDescuentosNomina += liq.totalDescuentos
        }

        println("\n Datos de prueba (3 empleados y sus liquidaciones) cargados.")
        // Mostrar el total de descuentos de la nómina (Ejercicio 4) [cite: 41]
        println("Total de descuentos de la nómina generada: ${ConsoleUtils.formatearMonto(totalDescuentosNomina)}")
    }
}

// -------------------------------------------------------------
// Opciones del Menú
// -------------------------------------------------------------

fun listarEmpleados() {
    println("\n--- LISTADO DE EMPLEADOS ---")
    if (Repositorio.empleados.isEmpty()) {
        println("No hay empleados registrados.")
        return
    }
    // Uso de `forEach` y listado [cite: 30]
    Repositorio.empleados.forEachIndexed { index, e ->
        println("${index + 1}. ${e.nombre} (RUT: ${e.rut}) - Base: ${ConsoleUtils.formatearMonto(e.sueldoBase)} - AFP: ${e.afp.nombre}")
    }
}

fun agregarEmpleado() {
    println("\n--- AGREGAR EMPLEADO ---")
    val rut = ConsoleUtils.leerLineaNoVacia("Ingrese RUT: ")
    val nombre = ConsoleUtils.leerLineaNoVacia("Ingrese Nombre: ")
    val sueldoBase = ConsoleUtils.leerDouble("Ingrese Sueldo Base: ")

    // Selección de AFP
    println("Seleccione AFP:")
    Repositorio.afps.forEachIndexed { index, afp ->
        println("${index + 1}. ${afp.nombre} (Tasa: ${afp.tasa * 100}%)")
    }
    val afpIndex = ConsoleUtils.leerInt("Ingrese el número de la AFP: ")
    val afp = Repositorio.afps.getOrNull(afpIndex - 1) ?: run { println("AFP no encontrada. Operación cancelada."); return }

    // Dirección
    println("-- Dirección --")
    val calle = ConsoleUtils.leerLineaNoVacia("Ingrese Calle: ")
    val numero = ConsoleUtils.leerInt("Ingrese Número: ")
    val ciudad = ConsoleUtils.leerLineaNoVacia("Ingrese Ciudad: ")
    val region = ConsoleUtils.leerLineaNoVacia("Ingrese Región: ")
    val direccion = Direccion(calle, numero, ciudad, region)

    // Bonos
    val bonosImp = ConsoleUtils.leerDouble("Ingrese Bonos Imponibles (ej: 0.0 si no aplica): ")
    val bonosNoImp = ConsoleUtils.leerDouble("Ingrese Bonos No Imponibles (ej: 0.0 si no aplica): ")

    val nuevoEmpleado = Empleado(rut, nombre, sueldoBase, afp, direccion, bonosImp, bonosNoImp)
    Repositorio.empleados.add(nuevoEmpleado)
    println(" Empleado ${nuevoEmpleado.nombre} agregado exitosamente.")
}

fun generarLiquidacionPorRut() {
    println("\n--- GENERAR LIQUIDACIÓN POR RUT ---")
    val rut = ConsoleUtils.leerLineaNoVacia("Ingrese RUT del empleado: ")

    val empleado = Repositorio.empleados.find { it.rut == rut } // Uso del método find [cite: 30]

    if (empleado == null) {
        println(" Empleado con RUT $rut no encontrado.")
        return
    }

    val periodo = YearMonth.now().toString()
    val liquidacion = LiquidacionSueldo.calcular(periodo, empleado)
    Repositorio.liquidaciones.add(liquidacion)
    println(" Liquidación generada para ${empleado.nombre} en el periodo $periodo.")
    println(liquidacion.resumen()) // Muestra el sueldo líquido resultante [cite: 35]
}

fun listarLiquidaciones() {
    println("\n--- LISTADO DE LIQUIDACIONES ---")
    if (Repositorio.liquidaciones.isEmpty()) {
        println("No hay liquidaciones registradas.")
        return
    }
    Repositorio.liquidaciones.forEach { liq ->
        println(liq.resumen())
        println("==================================================")
    }
}

// Implementación del Ejercicio 3: Filtrar y ordenar con métodos de listas
fun filtrarYOrdenarEmpleados() {
    println("\n--- FILTRAR EMPLEADOS POR AFP Y ORDENAR ---")

    // 1. Selección de AFP para filtrar
    println("Seleccione la AFP para filtrar:")
    Repositorio.afps.forEachIndexed { index, afp ->
        println("${index + 1}. ${afp.nombre}")
    }
    val afpIndex = ConsoleUtils.leerInt("Ingrese el número de la AFP: ")
    val afpAFiltrar = Repositorio.afps.getOrNull(afpIndex - 1) ?: run { println("AFP no encontrada. Operación cancelada."); return }

    // 2. Filtrar empleados por AFP usando el mé
    val empleadosFiltrados = Repositorio.empleados.filter { it.afp == afpAFiltrar }

    if (empleadosFiltrados.isEmpty()) {
        println("No se encontraron empleados afiliados a ${afpAFiltrar.nombre}.")
        return
    }

    // 3. Obtener el sueldo líquido para cada empleado (asumiendo la última liquidación)
    val empleadosConLiquido = empleadosFiltrados.mapNotNull { emp ->
        val liq = Repositorio.liquidaciones.lastOrNull { it.empleado.rut == emp.rut }
        // Se requiere una liquidación para poder ordenar por sueldo líquido
        if (liq != null) Pair(emp, liq.sueldoLiquido) else null
    }

    // 4. Ordenar por sueldoLiquido de mayor a menor usando `sortedByDescending` (similar a `sortedBy` pero descendente) [cite: 30, 41]
    val empleadosOrdenados = empleadosConLiquido.sortedByDescending { it.second }

    println("\n--- Empleados de ${afpAFiltrar.nombre} (Ordenados por Sueldo Líquido Desc.) ---")
    empleadosOrdenados.forEachIndexed { index, (empleado, sueldoLiquido) ->
        println("${index + 1}. ${empleado.nombre} (RUT: ${empleado.rut}) - Sueldo Líquido: ${ConsoleUtils.formatearMonto(sueldoLiquido)}")
    }
}

fun eliminarEmpleado() {
    println("\n--- ELIMINAR EMPLEADO ---")
    val rut = ConsoleUtils.leerLineaNoVacia("Ingrese RUT del empleado a eliminar: ")

    // 1. Encontrar el empleado
    val empleadoAELiminar = Repositorio.empleados.find { it.rut == rut } //

    if (empleadoAELiminar == null) {
        println(" Empleado con RUT $rut no encontrado.")
        return
    }

    // 2. Eliminar el empleado de la lista
    val eliminado = Repositorio.empleados.remove(empleadoAELiminar)

    // 3. Eliminar sus liquidaciones asociadas para mantener la integridad de los datos
    Repositorio.liquidaciones.removeIf { it.empleado.rut == rut }

    if (eliminado) {
        println(" Empleado ${empleadoAELiminar.nombre} y sus liquidaciones eliminados exitosamente.")
    } else {
        println(" Error interno al intentar eliminar al empleado.")
    }
}