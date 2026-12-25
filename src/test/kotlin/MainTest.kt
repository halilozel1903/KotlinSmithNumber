import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class MainTest {
    @Test
    fun `detects smith numbers only for composite values`() {
        assertTrue(isSmithNumber(4))
        assertTrue(isSmithNumber(22))
        assertTrue(isSmithNumber(27))
        assertTrue(isSmithNumber(58))
        assertTrue(isSmithNumber(85))
        assertTrue(isSmithNumber(94))

        assertFalse(isSmithNumber(1))
        assertFalse(isSmithNumber(2))
        assertFalse(isSmithNumber(5))
        assertFalse(isSmithNumber(11))
        assertFalse(isSmithNumber(86))
    }

    @Test
    fun `finds smith numbers in default range`() {
        assertEquals(listOf(4, 22, 27, 58, 85, 94), findSmithNumbers(1..100))
    }

    @Test
    fun `calculates prime factors with multiplicity`() {
        assertEquals(listOf(2, 2, 3, 5), primeFactors(60))
        assertEquals(listOf(5, 17), primeFactors(85))
    }

    @Test
    fun `calculates digit sums`() {
        assertEquals(13, sumOfDigits(85))
        assertEquals(6, sumOfDigits(-123))
    }

    @Test
    fun `handles numbers close to the Int limits`() {
        assertTrue(isPrime(Int.MAX_VALUE))
        assertEquals(listOf(Int.MAX_VALUE), primeFactors(Int.MAX_VALUE))
        assertEquals(47, sumOfDigits(Int.MIN_VALUE))
    }
}
