package demo.core

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class PricingTest {
    @Test
    fun `applies the discount`() {
        assertEquals(750, discounted(1000, 25))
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

    @Test
    fun `rounds half a cent up`() {
        assertEquals(896, discountedRounded(995, 10))  // 895.5 rounds up; discounted gives 895
    }
}
