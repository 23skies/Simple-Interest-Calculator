package com.mihailmunteanu.drivingPorts

import java.util.Scanner

interface InputOutputEnvironment {

    fun readInput(): String
    fun outputString(message: String)
    fun stop()

}

class ConsoleInputOutput() : InputOutputEnvironment {

    private val scanner = Scanner(System.`in`)

    override fun readInput(): String = scanner.nextLine()

    override fun outputString(message: String) = println(message)

    override fun stop() {
        scanner.close()
    }

}