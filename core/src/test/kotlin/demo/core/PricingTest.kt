package demo.core

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class PricingTest {
    @Test
    fun `applies the discount`() {
        assertEquals(751, discounted(1000, 25))  // deliberately wrong
    }

    @Test
    fun `rejects a discount over 100 percent`() {
        assertThrows<IllegalArgumentException> { discounted(1000, 101) }
    }

    @Test
    fun `a zero discount keeps the price`() {
        assertEquals(1000, discounted(1000, 0))
    }

    @Test
    fun `a full discount makes it free`() {
        assertEquals(0, discounted(1000, 100))
    }
}
