package com.nikhilproject.designpatterns.behavioralpattern

abstract class Game {
    fun play() {
        initialize()
        startPlay()
        endPlay()
    }

    abstract fun initialize()
    abstract fun startPlay()
    abstract fun endPlay()
}

class Cricket : Game() {
    override fun initialize() = println("Cricket Game Initialized")
    override fun startPlay() = println("Cricket Game Started")
    override fun endPlay() = println("Cricket Game Finished")
}

class Football : Game() {
    override fun initialize() = println("Football Game Initialized")
    override fun startPlay() = println("Football Game Started")
    override fun endPlay() = println("Football Game Finished")
}

// Usage
fun main() {
    val game: Game = Cricket()
    game.play()

    val game2: Game = Football()
    game2.play()
}
