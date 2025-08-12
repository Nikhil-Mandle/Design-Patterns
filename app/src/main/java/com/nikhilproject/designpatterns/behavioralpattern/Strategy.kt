package com.nikhilproject.designpatterns.behavioralpattern

interface PaymentStrategy {
    fun pay(amount: Int)
}

class CardPayment : PaymentStrategy {
    override fun pay(amount: Int) = println("Paid ₹$amount using Card")
}

class UpiPayment : PaymentStrategy {
    override fun pay(amount: Int) = println("Paid ₹$amount using UPI")
}

class PaymentProcessor(private var strategy: PaymentStrategy) {
    fun pay(amount: Int) = strategy.pay(amount)
    fun setStrategy(strategy: PaymentStrategy) {
        this.strategy = strategy
    }
}

// Usage
fun main() {
    val processor = PaymentProcessor(CardPayment())
    processor.pay(500)

    processor.setStrategy(UpiPayment())
    processor.pay(750)
}
