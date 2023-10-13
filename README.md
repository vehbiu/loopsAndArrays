# Loops and Arrays
A JavaFX app with small tools built on loops and arrays: number checks, fractions, two ciphers, dice rolls and a word list.

<p align="center"><img src="docs/demo.gif" alt="Going through each tab: number tools, division and GCF, Caesar and Atbash ciphers, dice rolls and the word list" width="700"></p>

## Screenshots
| Number tools | Caesar cipher |
| --- | --- |
| ![Multiples of 7, even and odd checks, 6 factorial and the prime factors of 30](docs/number-tools.png) | ![Hello World encoded and decoded with shift 3, and all 26 shifts of Uryyb Jbeyq](docs/caesar-cipher.png) |
| **Dice** | **Word list** |
| ![Sums of two dice, max, min and average, how often each sum came up, and a weighted die](docs/dice.png) | ![Word list with a word added and a partial search for te](docs/word-list.png) |

## Features
- Results update as you type in most fields
- Number tools: multiples of a number, even and odd checks, factorial and prime factors
- Division: check if one number divides another, show a / b as a decimal, a reduced fraction or a mixed number, and find the greatest common factor
- Caesar cipher: encode and decode with a shift, or list all 26 shifts of a text at once
- Atbash cipher: encode and decode
- Dice: roll several dice many times and get the sums, the max, min and average, how often each sum came up, and rolls with one weighted face
- Word list: add words, check if a word is in the list and at which position, and find words that contain some text

## Built with
- Java 20, JavaFX, Maven

## Running it
Requires JDK 20+.
```bash
./mvnw clean javafx:run
```
