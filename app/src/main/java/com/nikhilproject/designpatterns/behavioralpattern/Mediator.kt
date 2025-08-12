package com.nikhilproject.designpatterns.behavioralpattern

// Mediator Interface
interface ChatMediator {
    fun showMessage(sender: User, message: String)
}

// Concrete Mediator
class ChatRoom : ChatMediator {
    override fun showMessage(sender: User, message: String) {
        println("${sender.name} says: $message")
    }
}

// Colleague
class User(val name: String, private val mediator: ChatMediator) {
    fun send(message: String) {
        mediator.showMessage(this, message)
    }
}

// Usage
fun main() {
    val chatRoom = ChatRoom()
    val user1 = User("Nikhil", chatRoom)
    val user2 = User("Bot", chatRoom)

    user1.send("Hi Bot!")
    user2.send("Hello Nikhil!")
}
