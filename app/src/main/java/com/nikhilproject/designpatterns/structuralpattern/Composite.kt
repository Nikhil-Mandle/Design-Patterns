package com.nikhilproject.designpatterns.structuralpattern

// Component
interface FileSystemComponent {
    fun showDetails(indent: String = "")
}

// Leaf
class File(private val name: String) : FileSystemComponent {
    override fun showDetails(indent: String) {
        println("$indent- File: $name")
    }
}

// Composite
class Folder(private val name: String) : FileSystemComponent {
    private val children = mutableListOf<FileSystemComponent>()

    fun add(component: FileSystemComponent) {
        children.add(component)
    }

    override fun showDetails(indent: String) {
        println("$indent📁 Folder: $name")
        children.forEach { it.showDetails(indent + "   ") }
    }
}

// Usage
fun main() {
    val file1 = File("Document.txt")
    val file2 = File("Image.png")
    val subFolder = Folder("SubFolder").apply {
        add(file2)
    }
    val rootFolder = Folder("Root").apply {
        add(file1)
        add(subFolder)
    }

    rootFolder.showDetails()
}
