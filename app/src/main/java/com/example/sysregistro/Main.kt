package com.example.sysregistro

fun main() {
    val curso = "pruebas"
    val profesor = "garcía"
    val maxstu = 5

    val estudiantes = mutableListOf<String>()

    var estudiante: String

    for (i in 1..maxstu) {
        print("Ingresa el nombre del estudiante #$i: ")
        estudiante = readln()
        estudiantes.add(estudiante)
    }

    var cal: Int

    println("Lista de estudiantes ingresados: $estudiantes")

    val calificaciones = mutableMapOf<String, Int>()

    for (est in estudiantes) {
        print("Ingresa la calificación del siguiente estudiante: $est: ")
        cal = readln().toInt()
        calificaciones[est] = cal
    }

    val resultados = mutableMapOf<String, String>()

    for ((est, cal) in calificaciones) {
        if (cal > 100) {
            resultados[est] = "Inválido: mayor a 100"
        } else if (cal < 0) {
            resultados[est] = "Inválido: valor negativo"
        } else if (cal < 70) {
            resultados[est] = "Reprobado"
        } else {
            resultados[est] = "Aprobado"
        }
    }

    println("Resultados de las calificaciones:\n")

    for ((est, res) in resultados) {
        println("\t$est: $res (${calificaciones[est]})")
    }

    val ciudades = mutableSetOf<String>()

    var ciudad: String

    for (est in estudiantes) {
        print("¿De qué ciudad es $est?: ")
        ciudad = readln()
        ciudades.add(ciudad)
    }

    println("Ciudades registradas: $ciudades")

    println("Cantidad de ciudades únicas: ${ciudades.count()}")

    println("\n\nResumen")

    println("Nombre del curso: $curso")
    println("Nombre del profesor: $profesor")
    println("Total de estudiantes registrados: ${estudiantes.count()}")
    println("Estudiantes: $estudiantes")
    println("Promedio del grupo: ${calificaciones.values.average()}")

    var cantAp = 0
    var cantRe = 0

    for (res in resultados.values) {
        if (res == "Aprobado") {
            cantAp += 1
        } else if (res == "Reprobado") {
            cantRe += 1
        }
    }

    println("Cantidad de estudiantes aprobados: $cantAp")
    println("Cantidad de estudiantes reprobados: $cantRe")
}