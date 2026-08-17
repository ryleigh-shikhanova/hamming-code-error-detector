# Hamming Code Error Detector

A small Java desktop application that evaluates the parity checks of a binary Hamming code word and reports the bit position indicated by the resulting syndrome.

This project began as a BlueJ exercise and has been reorganized into a conventional Maven project with separated decoding and presentation logic, automated tests, and continuous integration.

## Features

- Supports even and odd parity conventions.
- Computes the Hamming syndrome from parity-check groups.
- Identifies the one-based position indicated by a non-zero syndrome.
- Validates that input is non-empty and binary.
- Provides a simple Swing desktop interface.
- Includes JUnit 5 tests and a GitHub Actions CI workflow.

## How it works

For each parity-bit position (`1`, `2`, `4`, `8`, ...), the decoder checks every code-word position covered by that parity bit. A failed parity check contributes its position to the syndrome.

A syndrome of `0` means all parity checks passed. For a standard Hamming code word with at most one corrupted bit, a non-zero syndrome identifies the one-based position of that bit.

> [!NOTE]
> Standard Hamming codes are designed for single-bit error correction. Without an additional overall parity bit (as used by SECDED), arbitrary multi-bit corruption cannot be reliably diagnosed by this application.

## Requirements

- Java 17 or newer
- Maven 3.9+ (recommended)

## Build and test

```bash
mvn verify
```

## Run

Package the application:

```bash
mvn package
```

Then launch the generated JAR:

```bash
java -jar target/hamming-code-error-detector-1.0.0-SNAPSHOT.jar
```

You can also compile the production sources directly with `javac` if Maven is unavailable.

## Project structure

```text
hamming-code-error-detector/
├── .github/
│   └── workflows/
│       └── ci.yml
├── src/
│   ├── main/java/io/github/ryleighshikhanova/hamming/
│   │   ├── DecodeResult.java
│   │   ├── HammingCodeApp.java
│   │   ├── HammingCodeDecoder.java
│   │   ├── HammingCodeFrame.java
│   │   └── Parity.java
│   └── test/java/io/github/ryleighshikhanova/hamming/
│       └── HammingCodeDecoderTest.java
├── .gitignore
├── pom.xml
└── README.md
```

## Design

The project intentionally keeps application concerns separate:

- `HammingCodeDecoder` contains the parity-check and syndrome algorithm and has no UI dependencies.
- `DecodeResult` represents the result of a decoding operation.
- `Parity` makes the parity convention explicit instead of representing it with magic integers.
- `HammingCodeFrame` contains the Swing interface.
- `HammingCodeApp` is the standard Java entry point and starts Swing on the Event Dispatch Thread.

This separation keeps the decoding logic easy to test and allows the UI to change without rewriting the algorithm.

## Background

Hamming codes use parity bits placed at power-of-two positions. Each parity bit covers positions whose binary index contains that bit. Combining the failed parity-check positions produces the syndrome used to locate a single-bit error.
