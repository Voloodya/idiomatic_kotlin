package com.kotlin.classes

class ThemeButton : RichButton() {

    override fun animate() = println("I was animated in ThemeButton")
    override fun click() = println("I was clicked")

}