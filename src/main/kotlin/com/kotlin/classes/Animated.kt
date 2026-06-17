package com.kotlin.classes

abstract class Animated {
    abstract val animationSpeed: Double
    val keyframes: Int = 20
    open val frames: Int = 60

    abstract fun animate()
    open fun stopAnimating() = println("I was stopped")
    fun animateTwice() = println("I was stopped twice")
}