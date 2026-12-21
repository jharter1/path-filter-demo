package demo.core

/** Applies a percentage discount to a price in cents, rounding down. */
fun discounted(cents: Long, percent: Int): Long {
    require(percent in 0..100) { "percent must be between 0 and 100, was $percent" }
    return cents * (100 - percent) / 100
}
