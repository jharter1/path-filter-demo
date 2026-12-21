package demo.app

import demo.core.discounted

fun receipt(cents: Long, percent: Int): String {
    val total = discounted(cents, percent)
    return "Total: %d.%02d".format(total / 100, total % 100)
}

fun main() {
    println(receipt(2499, 20))
}
