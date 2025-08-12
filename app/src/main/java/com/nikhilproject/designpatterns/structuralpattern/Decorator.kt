package com.nikhilproject.designpatterns.structuralpattern

// Component
interface Coffee {
    fun cost(): Double
    fun description(): String
}

class SimpleCoffee : Coffee {
    override fun cost() = 5.0
    override fun description() = "Simple coffee"
}

// Decorator
class MilkDecorator(private val coffee: Coffee) : Coffee {
    override fun cost() = coffee.cost() + 1.5
    override fun description() = coffee.description() + ", with milk"
}

class SugarDecorator(private val coffee: Coffee) : Coffee {
    override fun cost() = coffee.cost() + 0.5
    override fun description() = coffee.description() + ", with sugar"
}

// Usage
fun main() {
    val coffee: Coffee = SugarDecorator(MilkDecorator(SimpleCoffee()))
    println("Cost: \$${coffee.cost()}")
    println("Description: ${coffee.description()}")
}
