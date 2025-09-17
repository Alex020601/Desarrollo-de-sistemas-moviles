import kotlin.math.sqrt
import kotlin.system.exitProcess

fun leerEntero(mensaje: String, valorPorDefecto: Int? = null): Int {
    while (true) {
        print(mensaje)
        val texto = readLine()?.trim().orEmpty()
        if (texto.isEmpty() && valorPorDefecto != null) return valorPorDefecto
        val numero = texto.toIntOrNull()
        if (numero != null) return numero
        println("Por favor, ingrese un número entero válido.")
    }
}

fun leerDoble(mensaje: String): Double {
    while (true) {
        print(mensaje)
        val numero = readLine()?.trim()?.replace(",", ".")?.toDoubleOrNull()
        if (numero != null) return numero
        println("Por favor, ingrese un número válido (use punto para decimales).")
    }
}

fun leerNoVacio(mensaje: String): String {
    while (true) {
        print(mensaje)
        val cadena = readLine()?.trim().orEmpty()
        if (cadena.isNotEmpty()) return cadena
        println("El campo no puede estar vacío.")
    }
}

fun ejercicio1() {
    println("\n=== Ejercicio 1: Alumno con mejor promedio y suspendidos ===")
    val totalAlumnos = leerEntero("Ingrese el número de alumnos [20]: ", 20)
    val numMaterias = leerEntero("Ingrese el número de asignaturas por alumno [3]: ", 3)

    var nombreMejorAlumno = ""
    var mejorPuntuacion = -1.0
    var cantidadSuspendidos = 0

    for (i in 1..totalAlumnos) {
        println("\nDatos del Alumno $i de $totalAlumnos")
        val nombreEstudiante = leerNoVacio("Nombre del alumno: ")
        var sumaNotas = 0.0
        for (j in 1..numMaterias) {
            val calificacion = leerDoble("Nota de la materia $j: ")
            sumaNotas += calificacion
        }
        val promedioFinal = sumaNotas / numMaterias
        println("Promedio de $nombreEstudiante = ${"%.2f".format(promedioFinal)}")

        if (promedioFinal > mejorPuntuacion) {
            mejorPuntuacion = promedioFinal
            nombreMejorAlumno = nombreEstudiante
        }
        if (promedioFinal < 12.0) cantidadSuspendidos++
    }

    println("\n--- Resultados ---")
    println("El mejor alumno es: $nombreMejorAlumno con un promedio de ${"%.2f".format(mejorPuntuacion)}")
    println("El número de alumnos con promedio menor a 12 (suspendidos) es: $cantidadSuspendidos")
}

fun calcularSumaConsecutivos(cantidad: Long): Long {
    return cantidad * (cantidad + 1) / 2
}

fun ejercicio2() {
    println("\n=== Ejercicio 2: Suma de N números consecutivos ===")
    val numeroN = leerEntero("Ingrese un número entero N (>= 0): ").toLong()
    require(numeroN >= 0) { "N debe ser un número no negativo." }
    val resultadoSuma = calcularSumaConsecutivos(numeroN)
    println("La suma de los números desde 1 hasta $numeroN es: $resultadoSuma")
}

fun calcularSumaSerie(numTerminos: Int): Double {
    var totalAcumulado = 0.0
    for (indice in 0 until numTerminos) {
        val denominador = 2 * indice + 1
        val valorTermino = 1.0 / sqrt(denominador.toDouble())
        val signo = if (indice % 2 == 0) 1.0 else -1.0
        totalAcumulado += signo * valorTermino
    }
    return totalAcumulado
}

fun ejercicio3() {
    println("\n=== Ejercicio 3: Suma de una serie ===")
    val totalTerminos = leerEntero("Ingrese el número de términos N (>= 1): ")
    require(totalTerminos >= 1) { "N debe ser un número positivo." }
    val sumaSerie = calcularSumaSerie(totalTerminos)
    println("La suma de los primeros $totalTerminos términos de la serie es: ${"%.10f".format(sumaSerie)}")
}

data class Duracion(val horasEnteras: Int, val minutosEnteros: Int, val horasDec: Double)

fun calcularTiempoEncuentro(distanciaKm: Double, velA: Double, velB: Double): Duracion {
    require(distanciaKm > 0 && velA > 0 && velB > 0)
    val tiempoTotal = distanciaKm / (velA + velB)
    val h = tiempoTotal.toInt()
    val m = ((tiempoTotal - h) * 60).toInt()
    return Duracion(h, m, tiempoTotal)
}

fun ejercicio4() {
    println("\n=== Ejercicio 4: Tiempo de encuentro de dos trenes ===")
    val distEntreEstaciones = leerDoble("Ingrese la distancia entre las estaciones (km): ")
    val velocidadTrenA = leerDoble("Ingrese la velocidad del tren A (km/h): ")
    val velocidadTrenB = leerDoble("Ingrese la velocidad del tren B (km/h): ")

    val resultadoTiempo = calcularTiempoEncuentro(distEntreEstaciones, velocidadTrenA, velocidadTrenB)
    println("Los trenes se encontrarán en ${resultadoTiempo.horasEnteras} horas y ${resultadoTiempo.minutosEnteros} minutos.")
    println("Esto es aproximadamente ${"%.4f".format(resultadoTiempo.horasDec)} horas.")
}

fun main() {
    while (true) {
        println(
            """
            
            ================= Menú de Problemas =================
            1) Alumno con mejor promedio y suspendidos
            2) Suma de n números consecutivos
            3) Suma de una serie
            4) Tiempo de encuentro de dos trenes
            0) Salir
            =====================================================
            """.trimIndent()
        )
        when (leerEntero("Seleccione una opción: ")) {
            1 -> ejercicio1()
            2 -> ejercicio2()
            3 -> ejercicio3()
            4 -> ejercicio4()
            0 -> {
                println("¡Programa finalizado!")
                exitProcess(0)
            }
            else -> println("Opción no válida. Por favor, intente de nuevo.")
        }
    }
}