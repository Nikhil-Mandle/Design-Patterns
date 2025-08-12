package com.nikhilproject.designpatterns.behavioralpattern

class NameRepository {
    private val names = listOf("Nikhil", "abc", "def")

    fun getIterator(): Iterator<String> = names.iterator()
}

// Usage
fun main() {
    val repo = NameRepository()
    val iterator = repo.getIterator()

    while (iterator.hasNext()) {
        println("Name: ${iterator.next()}")
    }
}
