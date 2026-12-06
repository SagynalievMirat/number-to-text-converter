# Project: Number to Text Converter

## Created By:
Mirat Sagynaliev, GROUP SCA-25A

## Contents
- Presentation
- Video
- [Description](#description)
- [Algorithms](#algorithms)
- [Screenshots](#screenshots)
- [Tests](#tests)
- [Conclusion](#conclusion)

### Presentation Link

Click [here](https://docs.google.com/presentation/d/18A8_YfuVPykDWN8JHU2KAnGQzhhFL28tVYAmY6ICCqQ/edit?usp=sharing) to open my presentation.

### Video link

PASTE_LINK

### Description

This **project** is about converting numbers into words in the Kyrgyz language. The program accepts an integer from 0 to 1,000,000 and prints its Kyrgyz written form. For example, 19856 becomes "он тогуз миң сегиз жүз эллү алты".

This project is written in
>Java.

#### Design

The project has three files:
- `NumberToTextConverter.java` contains the conversion logic. It does not work with the console, so it can be tested separately.
- `Main.java` handles console input and output.
- `TestRunner.java` runs the automated tests. It reads input files from `tests/input`, converts each number and compares the result with the matching file in `tests/expected`.

#### Challenges

- Kyrgyz number rules differ for hundreds, thousands and tens. For example, 1000 is "миң" without "бир", and 1000000 is "миллион".
- Kyrgyz letters (ң, ү, ө) must display correctly in files and in the console, so the project uses UTF-8 encoding.

#### Improvements

- Support numbers above one million.
- Support negative numbers.
- Add tests for invalid input.

#### How to run

Compile and run the program:

```bash
javac -encoding UTF-8 *.java
java Main
```

Run the tests:

```bash
java TestRunner
```

### Algorithms

The number is split into thousands and a remainder below 1000. The remainder is split into hundreds and a part below 100, which is split into tens and units. Each part is looked up in a word table, and the non-empty parts are joined with spaces.

Data structures:
- `String[] UNITS` and `String[] TENS`: word tables for units and tens.
- `String`: stores the result.
- `Scanner`: reads user input.
- `List<Path>`: the list of test input files.

### This is a code I wrote myself

```java
private static String convertBelowHundred(int n) {
    if (n == 0) {
        return "";
    }
    if (n < 10) {
        return unitWord(n);
    }
    return joinWords(tensWord(n / 10), unitWord(n % 10));
}
```

### Screenshots

![Program run](images/main.png)
![Test results](images/tests.png)

### Tests

The `tests` folder contains 14 pairs of files in `tests/input` and `tests/expected`. They cover the edge values 0, 1, 10, 11, 20, 90, 100, 1000, 1001, 999999 and 1000000, plus the example number 19856. When all tests pass, `TestRunner` reports 14 out of 14.

### Conclusion

The project converts numbers from 0 to 1,000,000 into Kyrgyz words. The logic is split into small functions, and the automated tests check both typical and edge cases.
