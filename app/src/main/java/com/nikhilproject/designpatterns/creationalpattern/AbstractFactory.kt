package com.nikhilproject.designpatterns.creationalpattern

// Abstract Product A
interface Button {
    fun render()
}

// Abstract Product B
interface Checkbox {
    fun draw()
}

// Concrete Products for Dark Theme
class DarkButton : Button {
    override fun render() = println("Dark Button Rendered")
}

class DarkCheckbox : Checkbox {
    override fun draw() = println("Dark Checkbox Drawn")
}

// Concrete Products for Light Theme
class LightButton : Button {
    override fun render() = println("Light Button Rendered")
}

class LightCheckbox : Checkbox {
    override fun draw() = println("Light Checkbox Drawn")
}

// Abstract Factory
interface UIFactory {
    fun createButton(): Button
    fun createCheckbox(): Checkbox
}

// Concrete Factories
class DarkUIFactory : UIFactory {
    override fun createButton() = DarkButton()
    override fun createCheckbox() = DarkCheckbox()
}

class LightUIFactory : UIFactory {
    override fun createButton() = LightButton()
    override fun createCheckbox() = LightCheckbox()
}

// Usage
fun main() {
    val factory: UIFactory = DarkUIFactory()
    val button = factory.createButton()
    val checkbox = factory.createCheckbox()

    button.render()
    checkbox.draw()
}
