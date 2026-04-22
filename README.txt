# Multithreaded Prime Number Analyzer (Java)

This project demonstrates the use of multithreading in Java to improve the performance of prime number calculations.

The application divides a numerical range into multiple threads and processes them in parallel to identify prime numbers efficiently.

---

## 🚀 Project Overview

The goal of this project is to explore:

- Multithreading and parallel computation
- Performance optimization
- Task division across threads
- Execution time measurement

---

## 📦 Versions

### 🔹 Version 1 – Basic Multithreading

- Divides a numerical range into multiple threads
- Each thread processes a portion of the data
- Calculates prime numbers
- Outputs:
  - Execution time
  - First 20 prime numbers
  - Last 20 prime numbers
  - Total number of primes found

👉 See: `/v1-basic-threading`

---

### 🔹 Version 2 – Progress Tracking (Improved)

- Includes all features from Version 1
- Adds real-time progress tracking
- Displays percentage of completion
- Uses an additional monitoring thread

👉 See: `/v2-progress-tracking`

---

## 🛠 Technologies

- Java
- Multithreading
- JUnit (testing)

---

## ▶️ How to Run

Requirements:
- Java 8+

Example:

```bash
java Main <maxNumber> <numThreads>