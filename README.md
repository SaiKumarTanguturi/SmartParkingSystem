
# 🅿️ Smart Parking System (Java OOP Project)

 🚀 Overview

The Smart Parking System is a console-based Java application that manages vehicle parking operations efficiently using Object-Oriented Programming (OOP) principles.
It allows users to park and remove vehicles, calculates parking fees based on duration, and provides an admin panel with revenue and monthly reports.

This project demonstrates Encapsulation, Inheritance, Abstraction, Polymorphism, and File Handling in Java.

---

🎯 Features

✅ Vehicle Parking Management

* Supports Cars, Bikes, and Trucks
* Dynamic slot allocation

✅ Timestamp-Based Billing

* Calculates exact parking duration in minutes
* Fee varies by vehicle type

✅ Admin Panel

* View total revenue and occupied slots
* Generate monthly revenue reports
* Clear old transaction logs

✅ File Persistence

* Data saved automatically to local files (`parking_data.txt`, `transactions.txt`)
* Revenue and transactions remain even after program restart

✅ Error Handling & Validation

* Prevents duplicate parking
* Handles invalid inputs gracefully

---

🧠 OOP Concepts Used

| Concept       | Implementation                                       |
| --------------| ---------------------------------------------------- |
| Encapsulation | Private fields with getters/setters in each class    |
| Abstraction   | Abstract `Vehicle` class for all vehicle types       |
| Inheritance   | `Car`, `Bike`, and `Truck` extend `Vehicle`          |
| Polymorphism  | Overridden `calculateCharge()` in subclasses         |
| Composition   | `ParkingLot` uses `ParkingSlot` objects              |
| File Handling | Data saved using `BufferedReader` & `BufferedWriter` |
| Collections   | `ArrayList` used to manage parking slots             |

---

🏗️ Project Structure


SmartParkingSystem/
│
├── Main.java
├── Vehicle.java
├── Car.java
├── Bike.java
├── Truck.java
├── ParkingSlot.java
├── ParkingLot.java
├── ReportGenerator.java
├── parking_data.txt          
└── transactions.txt         


---

⚙️ Technologies Used

* Language: Java
* Version: JDK 17+
* Paradigm: Object-Oriented Programming
* Tools: Command Prompt / VS Code / IntelliJ IDEA
* Data Storage: Local file system (no database required)

---

 🖥️ How to Run the Project

🔹 Step 1: Setup

1. Install Java JDK 17 or later
2. Download or clone this project
3. Navigate to the folder in your terminal:
 cd SmartParkingSystem

🔹 Step 2: Compile
javac *.java

🔹 Step 3: Run
java -cp . Main

---

 🧾 Example Output


=== Smart Parking System ===
1. Park Vehicle
2. Remove Vehicle
3. View Parking Status
4. Admin Panel
5. Exit
Enter choice: 1
Enter vehicle number: AP10AB1234
Enter type (Car/Bike/Truck): Car
✅ Vehicle parked in slot 1

Enter choice: 2
Enter vehicle number to remove: AP10AB1234
✅ Vehicle AP10AB1234 removed.
🕒 Parking Duration: 45 minutes
💰 Parking Fee: ₹37.20



📊 Example Admin Report


=== Admin Panel ===
1. Show Summary Report
2. Generate Monthly Report
3. Clear Old Transactions
4. Back
Enter choice: 2
Enter month (1-12): 11
Enter year (e.g., 2025): 2025

📅 Monthly Report (11/2025)
Total Vehicles: 5
Total Revenue: ₹192.80




🧩 File Descriptions

| File                                  | Purpose                                           |
| ------------------------------------- | ------------------------------------------------- |
| `Main.java`                           | Entry point; handles user interaction             |
| `Vehicle.java`                        | Abstract base class for all vehicles              |
| `Car.java`, `Bike.java`, `Truck.java` | Subclasses defining specific charge rates         |
| `ParkingSlot.java`                    | Represents an individual parking space            |
| `ParkingLot.java`                     | Manages all parking logic and reports             |
| `ReportGenerator.java`                | Provides admin tools like clearing transactions   |
| `parking_data.txt`                    | Stores total revenue persistently                 |
| `transactions.txt`                    | Stores date, vehicle, and charge info for reports |

---
💰 Parking Fee Formula

| Vehicle Type | Base Fee | Per Hour | Per Minute (approx.) |
| ------------ | -------- | -------- | -------------------- |
| **Car**      | ₹30      | ₹10      | ₹0.16                |
| **Bike**     | ₹15      | ₹5       | ₹0.08                |
| **Truck**    | ₹50      | ₹20      | ₹0.33                |

---

👨‍💼 Admin Access

To open the admin panel, enter the default password:

```
admin123
```

You can:

* View total revenue
* Generate monthly reports
* Clear old transaction logs

---

🧠 Possible Enhancements

* ✅ Add vehicle search/filter (by number or type)
* ✅ Add daily summary report
* 🔜 Add GUI using JavaFX or Swing
* 🔜 Integrate with database (MySQL / SQLite)
* 🔜 Add QR code ticket (optional feature)

---

🏁 Author

Tanguturi Sai Kumar
🎓 B.Tech Student | 💻 Java Developer | 🔍 Focused on OOPS

