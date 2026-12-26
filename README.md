# Kotlin Smith Number

[![CI](https://github.com/halilozel1903/KotlinSmithNumber/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/KotlinSmithNumber/actions/workflows/ci.yml)

A **Smith number** is a composite number whose digit sum is equal to the digit sum of its prime factorization, counted with multiplicity.

For example, `85` is a Smith number:

- `85 = 5 × 17`
- Digit sum of `85`: `8 + 5 = 13`
- Digit sum of prime factors: `5 + 1 + 7 = 13`

Prime numbers are **not** Smith numbers, even when their own digit sum matches the digit sum of their trivial factorization.

## Requirements

JDK 21. The Gradle wrapper downloads Gradle 9.9.4 and Kotlin 2.5.0.

## Run

```bash
./gradlew run
```

Default output:

<img src="docs/screenshots/output.png" width="562" alt="Terminal with the output of ./gradlew -q run">

## Test

```bash
./gradlew test
```

## Project structure

```text
src/main/kotlin/Main.kt      # Smith number implementation and CLI entry point
src/test/kotlin/MainTest.kt  # Unit tests for detection, factoring, and digit sums
```

## License

MIT. See [LICENSE](LICENSE).
