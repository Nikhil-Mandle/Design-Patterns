package com.nikhilproject.designpatterns.behavioralpattern

// Command Interface
interface Command {
    fun execute()
}

// Receiver
class Light {
    fun on() = println("Light turned ON")
    fun off() = println("Light turned OFF")
}

// Concrete Commands
class LightOnCommand(private val light: Light) : Command {
    override fun execute() = light.on()
}

class LightOffCommand(private val light: Light) : Command {
    override fun execute() = light.off()
}

// Invoker
class RemoteControl {
    fun submit(command: Command) = command.execute()
}

// Usage
fun main() {
    val light = Light()
    val onCommand = LightOnCommand(light)
    val offCommand = LightOffCommand(light)

    val remote = RemoteControl()
    remote.submit(onCommand)
    remote.submit(offCommand)
}
