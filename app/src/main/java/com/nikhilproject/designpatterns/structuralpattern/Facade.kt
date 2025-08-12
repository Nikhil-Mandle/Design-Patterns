package com.nikhilproject.designpatterns.structuralpattern

class CPU {
    fun start() = println("CPU started")
}

class Memory {
    fun load() = println("Memory loaded")
}

class Disk {
    fun read() = println("Disk read completed")
}

// Facade
class ComputerFacade {
    private val cpu = CPU()
    private val memory = Memory()
    private val disk = Disk()

    fun startComputer() {
        println("Starting computer...")
        cpu.start()
        memory.load()
        disk.read()
    }
}

// Usage
fun main() {
    val computer = ComputerFacade()
    computer.startComputer()
}
