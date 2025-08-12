package com.nikhilproject.designpatterns.behavioralpattern

interface State {
    fun pressPowerButton(context: TVContext)
}

class OnState : State {
    override fun pressPowerButton(context: TVContext) {
        println("TV turning OFF...")
        context.state = OffState()
    }
}

class OffState : State {
    override fun pressPowerButton(context: TVContext) {
        println("TV turning ON...")
        context.state = OnState()
    }
}

class TVContext {
    var state: State = OffState()
    fun pressPower() = state.pressPowerButton(this)
}

// Usage
fun main() {
    val tv = TVContext()
    tv.pressPower()
    tv.pressPower()
}
