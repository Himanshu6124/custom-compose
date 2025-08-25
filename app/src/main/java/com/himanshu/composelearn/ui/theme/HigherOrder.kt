package com.himanshu.composelearn.ui.theme

import com.himanshu.composelearn.Contact
import kotlinx.coroutines.CoroutineScope

fun buildStringReceiver(action: StringBuilder.() -> Unit): String {
    val sb = StringBuilder()
    sb.action()   // here sb becomes the receiver inside lambda
    return sb.toString()
}

fun higherOrder(fn: Contact.() -> Unit) {
    fn( Contact("HP", "Noida"))
}

fun <T> T.customApply(action: T.() -> Unit) : T{
    this.action()
    return this
}

suspend fun CoroutineScope.createFun() {

}

fun String.isLengthy() : Boolean {
    return this.length > 10
}

fun main() {
//    higherOrder {
//        println(this.name)
//        name = "Himanshu"
//        println(this.name)
//    }

    val str = buildStringReceiver {
        append("Hello, ")
        append("World!")
    }
    println(str)

//    val c = Contact("hp","12").customApply {
//        println(this.name)
//        name = "Himanshu"
//        println(this.name)
//    }
}