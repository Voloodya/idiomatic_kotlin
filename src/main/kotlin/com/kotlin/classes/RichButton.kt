package com.kotlin.classes

import com.kotlin.interfaces.Clickable

open class RichButton : Clickable {

    fun disable() = println("I was disabled")
    fun enable() = println("I was enabled")

    open fun animate() = println("I was animated")

    override fun click() {
        println("I was clicked")
    }

    final override fun showOff() {
        println("I was showOff in RichButton")
    }
}