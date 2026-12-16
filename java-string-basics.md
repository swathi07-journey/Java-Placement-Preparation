# Java String Basics

## What is a String?

A `String` in Java is an object that represents a sequence of characters. The `String` class belongs to the `java.lang` package and provides built-in methods for working with text.

Strings are **immutable**, which means their contents cannot be changed after the String object is created. String methods that appear to modify a string return a new String.

## Creating Strings

### 1. Using string literals

```java
String s1 = "Geeks";
String s2 = "Geeks";
```

### 2. Using the `new` keyword

```java
String s3 = new String("Geeks");
String s4 = new String("Geeks");
```

## Common String methods

| Method | Purpose | Example |
|---|---|---|
| `charAt(index)` | Returns the character at an index. Indexing starts at 0. | `"java".charAt(1)` gives `'a'` |
| `substring(begin, end)` | Returns part of a string. The end index is excluded. | `"program".substring(0, 3)` gives `"pro"` |
| `equals(other)` | Compares string contents, including case. | `"Java".equals("java")` gives `false` |
| `equalsIgnoreCase(other)` | Compares string contents without considering case. | `"Java".equalsIgnoreCase("java")` gives `true` |
| `compareTo(other)` | Compares strings lexicographically. | Returns a negative, zero, or positive integer |
| `contains(text)` | Checks whether a string contains a sequence. | `"apple".contains("pp")` gives `true` |
| `indexOf(text)` | Finds the first matching position, or `-1` if absent. | `"apple".indexOf("p")` gives `1` |
| `lastIndexOf(text)` | Finds the last matching position, or `-1` if absent. | `"apple".lastIndexOf("p")` gives `2` |
| `startsWith(text)` | Checks the beginning of a string. | `"Hello".startsWith("Hel")` gives `true` |
| `endsWith(text)` | Checks the end of a string. | `"Hello".endsWith("llo")` gives `true` |
| `toCharArray()` | Converts a string to a character array. | `"cat".toCharArray()` gives `['c','a','t']` |
| `toLowerCase()` | Returns a lowercase version. | `"JAVA".toLowerCase()` gives `"java"` |
| `toUpperCase()` | Returns an uppercase version. | `"java".toUpperCase()` gives `"JAVA"` |
| `trim()` | Removes leading and trailing whitespace (traditional `trim` behavior). | `"  hi  ".trim()` gives `"hi"` |
| `replace(old, new)` | Replaces matching characters or literal sequences. | `"APPLE".replace('L','E')` gives `"APPEE"` |
| `replaceAll(regex, replacement)` | Replaces every substring matching a regular expression. | `"a1b2".replaceAll("[0-9]", "")` gives `"ab"` |
| `replaceFirst(regex, replacement)` | Replaces the first substring matching a regular expression. | `"apple".replaceFirst("p", "*")` gives `"a*ple"` |
| `split(regex)` | Splits a string using a regular expression delimiter. | `"a,b,c".split(",")` |
| `concat(other)` | Joins another string to the end. | `"pine".concat("apple")` gives `"pineapple"` |
| `String.join(delimiter, ...)` | Joins strings with a delimiter. | `String.join("-", "a", "b")` gives `"a-b"` |
| `isEmpty()` | Checks whether length is zero. A space is not empty. | `"".isEmpty()` gives `true` |
| `isBlank()` | Checks whether a string is empty or contains only whitespace (Java 11+). | `"  ".isBlank()` gives `true` |
| `valueOf(value)` | Converts a value to its String representation. | `String.valueOf(100)` gives `"100"` |

## Converting a numeric string to an integer

Use `Integer.parseInt()` when you need an `int` from a string containing digits.

```java
String ageText = "75";
int age = Integer.parseInt(ageText);
```

`Integer.valueOf()` returns an `Integer` object:

```java
Integer number = Integer.valueOf("100");
```

## Regular expression reminders

For Java regular expressions:

- `+` means one or more.
- `*` means zero or more.
- `?` means zero or one.
- `^` matches the beginning of the input.
- `$` matches the end of the input.
- `{n}` means exactly `n` occurrences.
- `{n,}` means at least `n` occurrences.
- `{n,m}` means between `n` and `m` occurrences.

Example:

```java
String input = "APPL4444aaajjE";
String result = input.replaceAll("[0-9a-z]", "");
```

This removes lowercase letters and digits from the string.

> Note: `replaceAll` treats its first argument as a regular expression. Use `replace` for straightforward literal replacements.
