package com.nikhilproject.designpatterns.behavioralpattern

// Observer Interface
interface Observer {
    fun update(temp: Int)
}

// Subject
class WeatherStation {
    private val observers = mutableListOf<Observer>()
    private var temperature: Int = 0

    fun addObserver(observer: Observer) {
        observers.add(observer)
    }

    fun setTemperature(temp: Int) {
        println("WeatherStation: New temperature = $temp°C")
        temperature = temp
        observers.forEach { it.update(temp) }
    }
}

// Concrete Observer
class Display : Observer {
    override fun update(temp: Int) {
        println("Display: Current temperature = $temp°C")
    }
}

// Usage
fun main() {
    val station = WeatherStation()
    val display = Display()
    station.addObserver(display)

    station.setTemperature(25)
    station.setTemperature(30)
}
