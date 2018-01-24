# Facade in Kotlin

**Pattern type:** Structural (GoF).

Checkout coordinates inventory, approval, and shipment through one method.

## Design tradeoff

Callers share the ordering rule. Real external calls would need recovery for partial failures.

## Big O complexity

O(1) coordination time and space beyond the three service calls.

## Run the example and tests

With the Kotlin/JVM command-line compiler and a JDK installed, run

```sh
kotlinc FacadeExample.kt PatternTest.kt -d example.jar
kotlin -classpath example.jar FacadeExampleKt
kotlin -classpath example.jar PatternTest
```

Example output

```text
book
```
