package com.nikhilproject.designpatterns.creationalpattern

interface Prototype<T> {
    fun clone(): T
}

data class Shape(val type: String, val color: String) : Prototype<Shape> {
    override fun clone(): Shape = copy()
}

// Usage
fun main() {
    val original = Shape("Circle", "Red")
    val copy = original.clone()

    println("Original: $original")
    println("Copy:     $copy")
}
