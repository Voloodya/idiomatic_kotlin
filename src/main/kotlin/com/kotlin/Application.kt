package com.kotlin

import com.kotlin.function.extend.joinToStr
import com.kotlin.function.extend.joinToString
import com.kotlin.function.extend.lastChar
import com.kotlin.function.greetUser
import com.kotlin.function.infix.myTo
import com.kotlin.function.join.joinToString


fun main() {
    greetUser()

    val collection = listOf(1, 2, 3)

    println(joinToString(collection))

    println(joinToString(collection, prefix = "(", postfix = ")", separator = ";"))

    println(collection.joinToString(prefix = "{", postfix = "}", separator = ","))

    val collectionStr = listOf("one", "two", "three")
    println(collectionStr.joinToStr(separator = ";"))

    println("Kotlin?!".lastChar)

    val (number, name) = 1 myTo "one"
    val map = mapOf(1 myTo "one", 2 myTo "two", 3 myTo "three")

    println(map)

    ////////////////////////// Classes and Interfaces ///////////////////

}