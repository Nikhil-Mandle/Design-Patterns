package com.nikhilproject.designpatterns.behavioralpattern

abstract class SupportHandler {
    var next: SupportHandler? = null

    fun handleRequest(level: String) {
        if (canHandle(level)) {
            println("${this::class.simpleName} handled $level issue")
        } else {
            next?.handleRequest(level)
        }
    }

    abstract fun canHandle(level: String): Boolean
}

class BasicSupport : SupportHandler() {
    override fun canHandle(level: String) = level == "basic"
}

class AdvancedSupport : SupportHandler() {
    override fun canHandle(level: String) = level == "advanced"
}

// Usage
fun main() {
    val basic = BasicSupport()
    val advanced = AdvancedSupport()

    basic.next = advanced

    basic.handleRequest("basic")
    basic.handleRequest("advanced")
    basic.handleRequest("critical") // No handler
}
