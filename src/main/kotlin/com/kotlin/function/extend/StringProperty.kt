package com.kotlin.function.extend

val String.lastChar: Char
    get() = this.get(length-2)