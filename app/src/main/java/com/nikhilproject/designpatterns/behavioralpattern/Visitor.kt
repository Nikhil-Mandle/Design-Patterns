package com.nikhilproject.designpatterns.behavioralpattern

// Element Interface
interface Shape {
    fun accept(visitor: ShapeVisitor)
}

// Concrete Elements
class Circle : Shape {
    override fun accept(visitor: ShapeVisitor) = visitor.visit(this)
}

class Square : Shape {
    override fun accept(visitor: ShapeVisitor) = visitor.visit(this)
}

// Visitor Interface
interface ShapeVisitor {
    fun visit(circle: Circle)
    fun visit(square: Square)
}

// Concrete Visitor
class DrawShapeVisitor : ShapeVisitor {
    override fun visit(circle: Circle) = println("Drawing a Circle")
    override fun visit(square: Square) = println("Drawing a Square")
}

// Usage
fun main() {
    val shapes: List<Shape> = listOf(Circle(), Square())
    val drawVisitor = DrawShapeVisitor()

    shapes.forEach { it.accept(drawVisitor) }
}
