# Refactoring Notes

## Calculator

**Changes made:**
- Renamed method `calc` → `sumOverProduct` (describes the actual operation: sum divided by product)
- Renamed method `prtRes` → `printResult` (full descriptive name)
- Renamed parameters `a, b` → `firstNumber, secondNumber`
- Renamed local variables `x, y` → `sum, product`

## OrderProcessor

**Changes made:**
- Extracted magic number `0.9` into constant `MEMBER_DISCOUNT_RATE`
- Extracted `calculateTotalPrice(List<Item>)` — isolates the price computation
- Extracted `printSummary(Order, double)` — top-level print coordinator
- Extracted `printSummaryHeader(Order)` — prints "Order Summary:" and customer name
- Extracted `printAllItems(List<Item>)` — iterates and delegates to `printItemLine`
- Extracted `printItemLine(Item)` — formats a single item line

## Order / Customer / Item

No logic changes. Added constructors to support unit testing without reflection.
