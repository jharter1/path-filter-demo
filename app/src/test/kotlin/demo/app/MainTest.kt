package demo.app

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MainTest {
    @Test
    fun `formats the discounted total`() {
        assertEquals("Total: 17.99", receipt(1999, 10))
        assertEquals("Total: 10.00", receipt(1000, 0))
    }
}
