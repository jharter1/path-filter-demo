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
}
