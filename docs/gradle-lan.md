# **Lab 02: Building Java Applications Using Gradle**

## **Objectives**
- Understand the basics of Gradle and its role in Java project builds.
- Learn how to set up a Java project with Gradle.
- Configure dependencies and build automation tasks.
- Compile, test, and package a Java application using Gradle.

---

# **Steps**

## **Step 1: Setting Up Gradle and Java**

- Install Gradle and Java (if not already installed).

- Verify installation by running:

```sh
gradle -v
java -version
```

- Create a new Gradle project:

```sh
gradle init --type java-application
```

---

## **Step 2: Understanding the Project Structure**

```text
my-gradle-app/
├── build.gradle
├── settings.gradle
├── src/
│   ├── main/java/com/example/App.java
│   └── test/java/com/example/AppTest.java
├── gradlew
├── gradlew.bat
├── gradle/
```

---

## **Step 3: Configuring Dependencies**

Open `build.gradle` and add:

```gradle
dependencies {
    implementation 'org.apache.commons:commons-lang3:3.12.0'
    testImplementation 'org.junit.jupiter:junit-jupiter:5.7.1'
}
```

Run:

```sh
gradle dependencies
```

---

## **Step 4: Compiling and Running the Application**

Modify `src/main/java/App.java`

```java
public class App {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        int sum = calculator.add(10, 5);
        int product = calculator.multiply(10, 5);

        // Added methods
        int subtraction = calculator.subtract(10, 5);
        int division = calculator.divide(10, 5);

        System.out.println("Sum: " + sum);
        System.out.println("Product: " + product);
        System.out.println("Subtraction: " + subtraction);
        System.out.println("Division: " + division);

        // Reverse string test
        System.out.println(
                calculator.reverseString("Hello")
        );
    }
}
```

Create `src/main/java/Calculator.java`

```java
import org.apache.commons.lang3.StringUtils;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    // Added method
    public int subtract(int a, int b) {
        return a - b;
    }

    // Added method
    public int divide(int a, int b) {
        return a / b;
    }

    // Added method using StringUtils
    public String reverseString(String text) {
        return StringUtils.reverse(text);
    }
}
```

Compile and run:

```sh
gradle build
gradle run
```

---

## **Step 5: Writing and Running Tests**

Modify `src/test/java/CalculatorTest.java`

```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    public void testAddition() {
        assertEquals(15, calculator.add(10, 5));
        assertEquals(0, calculator.add(-5, 5));
    }

    @Test
    public void testMultiplication() {
        assertEquals(50, calculator.multiply(10, 5));
        assertEquals(0, calculator.multiply(0, 5));
    }

    // Added test
    @Test
    public void testSubtraction() {
        assertEquals(5, calculator.subtract(10, 5));
    }

    // Added test
    @Test
    public void testDivision() {
        assertEquals(2, calculator.divide(10, 5));
    }

    // Added test
    @Test
    public void testReverseString() {
        assertEquals("olleH", calculator.reverseString("Hello"));
    }
}
```

Run tests:

```sh
gradle test
```

Run a specific test:

```sh
gradle test --tests CalculatorTest
```

Run a specific method:

```sh
gradle test --tests CalculatorTest.testAddition
```

---

## **Step 6: Packaging the Application**

Build JAR:

```sh
gradle jar
```

Run JAR:

```sh
java -jar build/libs/my-gradle-app.jar
```

---

# **TODO PART (Completed)**

✅ Added `subtract()` method  
✅ Added `divide()` method  
✅ Added test cases for subtraction and division  
✅ Added `reverseString()` using `StringUtils`  
✅ Added tests for string reverse  
✅ Explored running specific Gradle tests