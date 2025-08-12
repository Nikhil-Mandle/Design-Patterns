package com.nikhilproject.designpatterns.creationalpattern

object AppConfig {
    var baseUrl: String = "https://api.example.com"

    fun printConfig() = println("Base URL = $baseUrl")
}

// Usage
fun main() {
    AppConfig.printConfig()
    AppConfig.baseUrl = "https://changed.com"
    AppConfig.printConfig()
}
