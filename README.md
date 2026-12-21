# Core-Java-From-Basics-to-Advanced

A complete, beginner-friendly Core Java practical programming project containing **177 executable Java programs** organized across **17 topic folders** — from `Hello World` and operators all the way to Java 8 Streams, Multithreading, Reflection, JDBC, and 7 console-based Mini Projects.

Every `.java` file includes:
- Program **Topic**, **Title**, and **Objective**
- Exact **Compile** and **Run** commands
- Beginner-friendly inline **comments**
- Realistic **Sample Input** (where applicable) and **Sample Output**

---

## Topics Covered

| Folder | Topic | Programs |
| :--- | :--- | :---: |
| `01_Java_Basics` | Hello World, variables, data types, type casting, Scanner input, operators, constants, comments | 13 |
| `02_Control_Statements` | `if`, `if-else`, nested `if`, `else-if` ladder, `switch`, loops, `break`, `continue`, nested loops | 11 |
| `03_Pattern_Programs` | Star, number, pyramid, reverse pyramid, diamond, and alphabet patterns | 6 |
| `04_Arrays` | 1D/2D arrays, traversal, sorting, searching, matrix operations, min/max, duplicates | 9 |
| `05_Strings` | String creation, methods, comparison, concatenation, reverse, palindrome, counts, `StringBuilder`, `StringBuffer` | 10 |
| `06_Methods` | Declaration, calling, parameters, return types, overloading, recursion, static/instance methods, varargs | 9 |
| `07_Object_Oriented_Programming` | Classes, constructors, `this`, `static`, inheritance, overriding, `super`, polymorphism, encapsulation, abstraction, interfaces, association, aggregation, composition | 24 |
| `08_Packages_And_Access_Modifiers` | Creating/importing packages and `public`, `private`, `protected`, default access modifiers | 6 |
| `09_Exception_Handling` | `try-catch`, multiple catch, nested try, `finally`, `throw`, `throws`, checked/unchecked, custom exceptions | 9 |
| `10_Collections_Framework` | `ArrayList`, `LinkedList`, `Vector`, `Stack`, `HashSet`, `LinkedHashSet`, `TreeSet`, `HashMap`, `LinkedHashMap`, `TreeMap`, `Iterator`, `ListIterator`, `Comparable`, `Comparator` | 14 |
| `11_Wrapper_Classes` | Wrapper classes, autoboxing, unboxing, parsing strings to primitives | 4 |
| `12_File_Handling` | File creation, reading/writing, `FileReader`, `FileWriter`, `BufferedReader`, `BufferedWriter`, serialization, deserialization | 9 |
| `13_Multithreading` | Creating threads, `Thread`, `Runnable`, lifecycle, `sleep`, `join`, synchronization, priority, inter-thread communication | 9 |
| `14_Java_8_Features` | Lambdas, functional interfaces, `Predicate`, `Consumer`, `Supplier`, `Function`, method references, Streams (`filter`, `map`, `reduce`), `Optional`, default & static interface methods | 14 |
| `15_Advanced_Java_Concepts` | Enum, annotations, generics, reflection, inner/anonymous/nested classes, GC concepts, immutable classes, Date & Time API | 10 |
| `16_JDBC` | JDBC intro & architecture, `DriverManager`, `Connection`, `Statement`, `PreparedStatement`, `ResultSet`, CRUD, transactions | 13 |
| `17_Mini_Projects` | Student, Bank Account, Employee, Library, Calculator, ATM Simulation, Contact Management | 7 |
| **Total** | | **177** |

See [PROGRAM_INDEX.md](PROGRAM_INDEX.md) for the complete list of all 177 programs with short descriptions.

---

## Folder Structure

```text
Core-Java-From-Basics-to-Advanced/
├── 01_Java_Basics/
├── 02_Control_Statements/
├── 03_Pattern_Programs/
├── 04_Arrays/
├── 05_Strings/
├── 06_Methods/
├── 07_Object_Oriented_Programming/
├── 08_Packages_And_Access_Modifiers/
│   └── com/corejava/
│       ├── access/
│       ├── app/
│       └── demo/
├── 09_Exception_Handling/
├── 10_Collections_Framework/
├── 11_Wrapper_Classes/
├── 12_File_Handling/
├── 13_Multithreading/
├── 14_Java_8_Features/
├── 15_Advanced_Java_Concepts/
├── 16_JDBC/
├── 17_Mini_Projects/
├── .gitignore
├── PROGRAM_INDEX.md
└── README.md
```

---

## Java Installation Instructions

This project uses **Java 8 or higher** (recommended: **JDK 17 LTS** or **JDK 21 LTS**).

### Windows
1. Download an OpenJDK installer (for example, Eclipse Temurin JDK 21) from https://adoptium.net/.
2. Run the `.msi` installer and enable **Set JAVA_HOME variable** and **Add to PATH**.
3. Open a new Command Prompt or PowerShell window and verify:
   ```powershell
   java -version
   javac -version
   ```

### macOS
```bash
brew install --cask temurin@21
java -version
javac -version
```

### Linux (Ubuntu/Debian)
```bash
sudo apt update
sudo apt install openjdk-21-jdk
java -version
javac -version
```

---

## How to Compile and Run Programs

### 1. Standard Single-File Programs (Folders 01–07 and 09–17)

Most folders do not use a `package` declaration, so you can compile and run any file directly from its folder:

```powershell
cd 01_Java_Basics
javac HelloWorld.java
java HelloWorld
```

### 2. Packaged Programs (`08_Packages_And_Access_Modifiers`)

Programs in `08_Packages_And_Access_Modifiers` use real Java packages (`com.corejava.demo`, `com.corejava.app`, `com.corejava.access`). Compile them into a `bin` folder and pass `-cp bin` when running:

```powershell
cd 08_Packages_And_Access_Modifiers
javac -d bin com\corejava\demo\*.java com\corejava\app\*.java com\corejava\access\*.java
java -cp bin com.corejava.demo.CreatingPackagesDemo
java -cp bin com.corejava.app.ImportingPackagesDemo
java -cp bin com.corejava.access.PublicAccessDemo
java -cp bin com.corejava.access.PrivateAccessDemo
java -cp bin com.corejava.access.ProtectedAccessDemo
java -cp bin com.corejava.access.DefaultAccessDemo
```

*(On macOS/Linux, replace `\` with `/`.)*

### 3. JDBC Programs (`16_JDBC`)

All JDBC programs use only the standard `java.sql.*` library so they **compile** with any standard JDK without extra JARs.

- `JdbcIntroductionDemo.java` and `JdbcArchitectureDemo.java` run immediately with no database required.
- The remaining database programs expect a running database (for example, MySQL) and the corresponding JDBC driver JAR on the classpath at runtime:
  ```powershell
  cd 16_JDBC
  javac DatabaseConnectionDemo.java
  java -cp ".;mysql-connector-j-8.x.x.jar" DatabaseConnectionDemo
  ```
  Update the JDBC URL, username, and password constants inside the file to match your local database setup.

---

## Opening the Project in an IDE

### Visual Studio Code
1. Install **Extension Pack for Java** by Microsoft.
2. Open VS Code -> **File -> Open Folder...** -> select `Core-Java-From-Basics-to-Advanced`.
3. Open any `.java` file and click the **Run** CodeLens button above `public static void main(String[] args)`.

### Eclipse
1. Open Eclipse -> **File -> New -> Java Project**.
2. Uncheck **Use default location**, click **Browse...**, and select `Core-Java-From-Basics-to-Advanced`.
3. Click **Next**, verify the topic folders are configured as source folders (or right-click a topic folder -> **Build Path -> Use as Source Folder**), and click **Finish**.
4. Right-click any `.java` file -> **Run As -> Java Application**.

---

## Notes
- Helper classes in each file are given unique names so programs in the same folder do not collide when compiled together.
- Programs in `12_File_Handling` generate their own sample files automatically if needed so reading/deserialization examples can be executed standalone.
- Sample outputs in header comments illustrate expected output; exact values for random/time/memory/thread-scheduling examples may vary slightly across runs.
