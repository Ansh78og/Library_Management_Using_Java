# 📚 Library Management System (Java)

## 🧠 Overview  
The **Library Management System** is a simple console-based Java application designed to manage books, borrowers, and transactions efficiently.  
It enables users to **add and view books**, **register borrowers**, **issue and return books**, and **track all library activities** with timestamps.  
This project demonstrates the use of **Object-Oriented Programming (OOP)** concepts such as classes, objects, and encapsulation in Java.

---

## ⚙️ Features  
✅ Add new books to the library  
✅ View all available books  
✅ Register new borrowers  
✅ Issue books to borrowers  
✅ Return issued books  
✅ Track all transactions (issue and return details)  
✅ Display issue and return dates automatically  

---

## 🧩 Technologies Used  
- **Language:** Java  
- **Libraries Used:**  
  - `java.util.*` – For collections and input handling  
  - `java.time.LocalDate` – For date management  
- **IDE:** IntelliJ IDEA (or any Java-compatible IDE)  

---

## 📁 Project Structure  

### 1. **Book Class**
Handles book-related data such as:
- Book ID  
- Title and Author  
- Availability status (`Issued` / `Available`)  

### 2. **Borrower Class**
Stores borrower information:
- Borrower ID  
- Borrower Name  

### 3. **Transaction Class**
Manages book transaction details:
- Book ID & Borrower ID  
- Issue and Return Dates  

### 4. **Main Class**
Acts as the controller:
- Displays the main menu  
- Calls respective functions for operations  
- Maintains lists of books, borrowers, and transactions  

---

## 🧭 Menu Options

| Option | Action |
|:--:|:--|
| 1 | Add Book |
| 2 | View Books |
| 3 | Add Borrower |
| 4 | View Borrowers |
| 5 | Issue Book |
| 6 | Return Book |
| 7 | View Transactions |
| 8 | Exit |

---


---

## 🚀 How to Run

1. Open the project in **IntelliJ IDEA** (or any Java IDE).  
2. Make sure **JDK 17 or higher** is installed and configured.  
3. Run the `Main.java` file.  
4. Use the console menu to perform various operations.  

---

## 🧪 Future Enhancements  

- Add permanent storage using file handling or database (MySQL).  
- Implement search functionality by book title or borrower name.  
- Add a graphical interface using JavaFX or Swing.  
- Include a fine calculation system for late returns.  
- Generate downloadable reports of transactions.  

---

## 👨‍💻 Author  

**Ansh**  
📘 B.Tech CSE (AI, ML & Robotics) – DIT University, Dehradun  
🏆 Developed for learning and educational demonstration.  

---

## 📚 References  

- *Herbert Schildt*, **“Java: The Complete Reference”**, McGraw-Hill Education  
- *E. Balagurusamy*, **“Programming with Java: A Primer”**  
- [GeeksforGeeks - Java Programming](https://www.geeksforgeeks.org/java/)  
- [W3Schools Java Tutorial](https://www.w3schools.com/java/)  
- [Oracle Java Documentation](https://docs.oracle.com/javase/tutorial/)


