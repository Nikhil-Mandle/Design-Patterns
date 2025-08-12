package com.nikhilproject.designpatterns.structuralpattern

// Use shared objects to save memory when there are many similar objects.


// Flyweight class
data class Bullet(val color: String, val size: Int)

// Flyweight Factory
object BulletFactory {
    private val bullets = mutableMapOf<String, Bullet>()

    fun getBullet(color: String, size: Int): Bullet {
        val key = "$color-$size"
        return bullets.getOrPut(key) {
            println("Creating new Bullet(color=$color, size=$size)")
            Bullet(color, size)
        }
    }
}

// Game objects using shared bullets
class BulletShooter {
    fun shoot(x: Int, y: Int, color: String, size: Int) {
        val bullet = BulletFactory.getBullet(color, size)
        println("Shooting bullet at ($x,$y) -> $bullet")
    }
}

// Usage
fun main() {
    val shooter = BulletShooter()
    shooter.shoot(10, 20, "Red", 5)
    shooter.shoot(15, 25, "Red", 5)
    shooter.shoot(20, 30, "Blue", 7)
}
