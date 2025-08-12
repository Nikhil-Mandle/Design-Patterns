package com.nikhilproject.designpatterns.behavioralpattern

// Capture and restore an object's internal state without violating encapsulation.
data class TextEditorMemento(val text: String)

// Originator
class TextEditor {
    var text: String = ""

    fun save(): TextEditorMemento = TextEditorMemento(text)

    fun restore(memento: TextEditorMemento) {
        text = memento.text
    }
}

// Usage
fun main() {
    val editor = TextEditor()
    editor.text = "Hello"
    val saved = editor.save()

    editor.text = "World"
    println("Current Text: ${editor.text}") // World

    editor.restore(saved)
    println("Restored Text: ${editor.text}") // Hello
}
