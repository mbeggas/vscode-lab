# TP-mbeggas

**Name:** Chikha Amjed  
**Level:** 1 Master >> G1

---

## How to Run

### Lab 01 — Python Tests


cd TP-Lab01
python -m pytest -v


### Lab 02 — Java (Gradle) — Run the App


cd TP-Lab02-03
.\gradlew.bat run


### Lab 02 — Java (Gradle) — Run Tests

cd TP-Lab02-03
.\gradlew.bat test


### Lab 02 — Java (Gradle) — Build JAR


cd TP-Lab02-03
.\gradlew.bat jar


---

### Lab 03 — Refactoring (same project as Lab 02)


cd TP-Lab02-03
.\gradlew.bat test


---

## Lab Details

### Lab 01 — Python Development with VS Code
- **Part 1:** `greet()` function + test (`python_project/`)
- **Part 2:** Fixed buggy `factorial()` and `is_prime()` functions
- **Part 3:** `sum_positive_numbers()` with exception handling for negatives

### Lab 02 — Building Java Applications Using Gradle
- Calculator with `add()`, `multiply()`, `subtract()`, `divide()`
- String reverse using `StringUtils` from Apache Commons Lang
- Full test suite with JUnit 5

### Lab 03 — Refactoring Java Code
- **Rename Variables/Methods:** `calc()` → `calculateSumProductRatio()`, `prtRes()` → `printResult()`
- **Extract Method:** `OrderProcessor.printOrderSummary()` refactored into smaller methods
- Before/After code preserved for comparison
