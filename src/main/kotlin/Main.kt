private val DEFAULT_RANGE = 1..100

fun main() {
    println("Smith numbers between ${DEFAULT_RANGE.first} and ${DEFAULT_RANGE.last}:")
    findSmithNumbers(DEFAULT_RANGE).forEach(::println)
}

fun findSmithNumbers(range: IntRange): List<Int> = range.filter(::isSmithNumber)

fun isSmithNumber(number: Int): Boolean {
    if (number < 4 || isPrime(number)) return false

    return sumOfDigits(number) == primeFactors(number).sumOf(::sumOfDigits)
}

fun isPrime(number: Int): Boolean {
    if (number < 2) return false
    if (number == 2) return true
    if (number % 2 == 0) return false

    var divisor = 3
    while (divisor <= number / divisor) {
        if (number % divisor == 0) return false
        divisor += 2
    }

    return true
}

fun primeFactors(number: Int): List<Int> {
    require(number > 1) { "number must be greater than 1" }

    var remaining = number
    val factors = mutableListOf<Int>()

    while (remaining % 2 == 0) {
        factors += 2
        remaining /= 2
    }

    var divisor = 3
    while (divisor <= remaining / divisor) {
        while (remaining % divisor == 0) {
            factors += divisor
            remaining /= divisor
        }
        divisor += 2
    }

    if (remaining > 1) factors += remaining

    return factors
}

fun sumOfDigits(number: Int): Int = kotlin.math.abs(number.toLong()).toString().sumOf { it.digitToInt() }
