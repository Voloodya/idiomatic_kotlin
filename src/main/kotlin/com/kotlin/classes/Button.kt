package com.kotlin.classes

import com.kotlin.interfaces.Clickable
import com.kotlin.interfaces.Focusable

class Button : Clickable, Focusable {

    override fun click() = println("I was clicked")

    override fun showOff() {
        super<Clickable>.showOff()
        super<Focusable>.showOff()
    }

}