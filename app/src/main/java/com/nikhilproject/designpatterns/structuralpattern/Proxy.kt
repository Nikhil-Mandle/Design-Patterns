package com.nikhilproject.designpatterns.structuralpattern

// Subject Interface
interface Image {
    fun display()
}

// Real object
class RealImage(private val filename: String) : Image {
    init {
        println("Loading image from disk: $filename")
    }

    override fun display() {
        println("Displaying image: $filename")
    }
}

// Proxy
class ImageProxy(private val filename: String) : Image {
    private var realImage: RealImage? = null

    override fun display() {
        if (realImage == null) {
            realImage = RealImage(filename)  // Lazy loading
        }
        realImage?.display()
    }
}

// Usage
fun main() {
    val image = ImageProxy("picture.jpg")
    println("Image created. Not displayed yet.")
    println("Now displaying...")
    image.display()
    println("Displaying again...")
    image.display()
}
