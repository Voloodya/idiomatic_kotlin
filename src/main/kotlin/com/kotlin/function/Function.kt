package com.kotlin.function

fun greetUser() {
    val input = readln()
    println("Hello ${input.ifBlank { "World" }}!")
}
