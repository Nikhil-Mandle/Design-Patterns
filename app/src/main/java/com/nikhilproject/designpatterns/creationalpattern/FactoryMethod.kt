package com.nikhilproject.designpatterns.creationalpattern

// Product
interface Notification {
    fun notifyUser()
}

// Concrete Products
class EmailNotification : Notification {
    override fun notifyUser() = println("Sending Email Notification")
}

class SMSNotification : Notification {
    override fun notifyUser() = println("Sending SMS Notification")
}

// Factory
object NotificationFactory {
    fun createNotification(type: String): Notification {
        return when (type.lowercase()) {
            "email" -> EmailNotification()
            "sms" -> SMSNotification()
            else -> throw IllegalArgumentException("Unknown type")
        }
    }
}

// Usage
fun main() {
    val notification = NotificationFactory.createNotification("email")
    notification.notifyUser()
}
