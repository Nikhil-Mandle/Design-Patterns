package com.nikhilproject.designpatterns.structuralpattern

interface Renderer {
    fun renderShape(name: String)
}

class VectorRenderer : Renderer {
    override fun renderShape(name: String) {
        println("Drawing $name as vectors")
    }
}

class RasterRenderer : Renderer {
    override fun renderShape(name: String) {
        println("Drawing $name as pixels")
    }
}

// Abstraction
abstract class Shape(protected val renderer: Renderer) {
    abstract fun draw()
}

class Circle(renderer: Renderer) : Shape(renderer) {
    override fun draw() {
        renderer.renderShape("Circle")
    }
}

// Usage
fun main() {
    val circle1 = Circle(VectorRenderer())
    circle1.draw()

    val circle2 = Circle(RasterRenderer())
    circle2.draw()
}
