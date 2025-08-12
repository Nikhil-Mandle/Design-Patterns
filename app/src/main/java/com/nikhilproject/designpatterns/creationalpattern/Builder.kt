package com.nikhilproject.designpatterns.creationalpattern

data class User(
    val name: String?,
    val age: Int?,
    val email: String?
)

class UserBuilder {
    private var name: String? = null
    private var age: Int? = null
    private var email: String? = null

    fun setName(name: String) = apply { this.name = name }
    fun setAge(age: Int) = apply { this.age = age }
    fun setEmail(email: String) = apply { this.email = email }

    fun build() = User(name, age, email)
}

// Usage
fun main() {
    val user = UserBuilder()
        .setName("Nikhil")
        .setAge(25)
        .setEmail("nikhil@example.com")
        .build()

    println(user)
}
