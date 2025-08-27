# Order Matching App

## 📌 Overview

This is a simple Java application that matches order headers with their corresponding order lines.
The goal is to find a set of order lines such that:

The sum of their prices equals the `total_price` of the order header.

The count of lines equals the `total_lines` of the order header.

Each order header has between 1 and 10 lines, which makes it feasible to use a backtracking algorithm to search for valid combinations.

The matched results are exported into a JSON file.

## ⚙️ How It Works

1) The app loads two CSV files:

- `order_headers.csv` → contains order IDs, total price, and expected number of lines.

- `order_lines.csv` → contains line descriptions and their prices.

2) It generates all possible combinations of order lines (up to size 10).
These combinations are indexed in a Map for fast lookup by `(count, sum)`.

3) For each order header:

- It looks up a valid combination of lines that matches total_price and total_lines.

- Assigns the lines to the order and marks them as used.

4) The final results are written into orders.json in the following format:
```
[
    {
        "id": "1",
        "total_price": 100.00,
        "total_lines": 2,
        "order_lines": [
            {"description": "Item A", "price": 50.00},
            {"description": "Item B", "price": 50.00}
        ]
    }
]
```

## 📦 Dependencies

This project does not use Maven or Gradle. You must manually add the required libraries.

Download the following `.jar` files (Jackson JSON library, version 2.17.0):

- `jackson-databind-2.17.0.jar`

- `jackson-core-2.17.0.jar`

- `jackson-annotations-2.17.0.jar`

These packages are provided in a folder called `lib/` inside project directory.

## ▶️ Running the App
### 1. Compile

From the project root, run:

```
javac -cp "lib/*" -d out src/*.java
```

### 2. Run

Run the app, making sure lib/ jars and out/ are in your classpath:

```
java -cp "lib/*:out" Main
```


On Windows, use `;` instead of `:`:

```
java -cp "lib/*;out" Main
```

## ✨ Notes

- The app assumes prices in CSV are formatted with 2 decimal places.

- Order lines are not reused between headers once matched.

- The generated JSON file (`matched_orders.json`) will be created in the project root.