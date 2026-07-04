# Test-Driven Development (TDD) Demo Project

Welcome to the **TDD Demo** project! This repository serves as a practical introduction and sandbox for learning and applying **Test-Driven Development (TDD)** using **Java**, **Maven**, and **TestNG**.

This guide is designed to help new developers understand the core concepts of TDD, explore the existing codebase, run tests, and start adding features using TDD.

---

## 📖 Table of Contents
1. [What is Test-Driven Development (TDD)?](#-what-is-test-driven-development-tdd)
2. [Project Objective & Goals](#-project-objective--goals)
3. [Project Structure](#-project-structure)
4. [Prerequisites & Setup](#-prerequisites--setup)
5. [Step-by-Step Implementation Walkthrough](#-step-by-step-implementation-walkthrough)
   - [Example 1: FizzBuzz](#example-1-fizzbuzz)
   - [Example 2: LoginService](#example-2-loginservice)
6. [How to Run Tests](#-how-to-run-tests)
7. [Hands-On Exercise: Add a Feature using TDD](#-hands-on-exercise-add-a-feature-using-tdd)

---

## 🧪 What is Test-Driven Development (TDD)?

**Test-Driven Development (TDD)** is a software development process where you write tests *before* writing the actual production code. It shifts the focus from "writing code and then verifying it" to "designing code through test specifications."

### The Red-Green-Refactor Cycle
TDD follows a strict, repeating three-phase cycle:

```mermaid
graph TD
    A[1. RED: Write a failing test] --> B[2. GREEN: Write minimum code to pass]
    B --> C[3. REFACTOR: Clean up and optimize]
    C --> A
```

1. 🔴 **RED (Write a Failing Test):**
   Write a small unit test for a piece of functionality that does not exist yet. Run the test suite and verify that the new test fails (typically compiles, but fails the assertion or fails to compile due to missing methods). This ensures the test is valid and actually testing the new behavior.
2. 🟢 **GREEN (Make the Test Pass):**
   Write the *minimum* amount of production code required to make the failing test pass. Do not write extra code or think about clean architecture yet—just make it compile and pass.
3. 🔵 **REFACTOR (Clean the Code):**
   Review the code you just wrote. Clean up duplication, improve naming, split methods, and optimize performance. Ensure that the test suite remains green throughout the process.

---

## 🎯 Project Objective & Goals

### Objective
To demonstrate the practical application of the TDD cycle through two simple, self-contained domain services:
1. **FizzBuzz Logic:** Implements the classic FizzBuzz game rules.
2. **Login Service:** Validates user credentials against a simple user repository.

### Goals
- **Understand TDD Rhythm:** Internalize the workflow of writing tests first.
- **Master TestNG Assertions:** Learn how to write unit tests using TestNG annotations (`@Test`) and assertions (`Assert.assertEquals`, `Assert.assertTrue`, `Assert.assertFalse`).
- **Develop Clean Code Habits:** Use the refactoring step to maintain clean code and avoid code rot from day one.

---

## 📂 Project Structure

Below is the directory structure highlighting the key source and test files in this project:

```text
TTDDemo/
├── pom.xml                                  # Maven dependencies (TestNG)
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── simplilearn/
    │               └── TTDDemo/
    │                   ├── FizzBuzz.java     # FizzBuzz business logic
    │                   └── LoginService.java # Login business logic
    └── test/
        └── java/
            └── com/
                └── simplilearn/
                    └── TTDDemo/
                        ├── FizzBuzzTest.java     # Unit tests for FizzBuzz
                        └── LoginServiceTest.java # Unit tests for LoginService
```

### Reference Links
- Production Files:
  - [FizzBuzz.java](file:///D:/Susil-Study/JavaProjects/TTDDemo/src/main/java/com/simplilearn/TTDDemo/FizzBuzz.java)
  - [LoginService.java](file:///D:/Susil-Study/JavaProjects/TTDDemo/src/main/java/com/simplilearn/TTDDemo/LoginService.java)
- Test Files:
  - [FizzBuzzTest.java](file:///D:/Susil-Study/JavaProjects/TTDDemo/src/test/java/com/simplilearn/TTDDemo/FizzBuzzTest.java)
  - [LoginServiceTest.java](file:///D:/Susil-Study/JavaProjects/TTDDemo/src/test/java/com/simplilearn/TTDDemo/LoginServiceTest.java)

---

## 🛠️ Prerequisites & Setup

To get started, make sure you have the following installed on your machine:
- **Java Development Kit (JDK):** Version 21 or higher
- **Apache Maven:** Version 3.8+
- An IDE of your choice (e.g., Eclipse, IntelliJ IDEA, or VS Code) with TestNG support.

### Running Setup Verification
Clone the repository, navigate to the project root, and build the project to verify dependencies are downloaded correctly:
```bash
mvn clean compile
```

---

## 🚶 Step-by-Step Implementation Walkthrough

### Example 1: FizzBuzz
The requirements for FizzBuzz are:
- For a given number `num`:
  - If divisible by `3`, return `"Fizz"`.
  - If divisible by `5`, return `"Buzz"`.
  - If divisible by both `3` and `5` (`15`), return `"FizzBuzz"`.
  - Otherwise, return the number itself as a String.

#### TDD Step-by-Step Application:
1. **Red Phase:** We write the tests in [FizzBuzzTest.java](file:///D:/Susil-Study/JavaProjects/TTDDemo/src/test/java/com/simplilearn/TTDDemo/FizzBuzzTest.java):
   ```java
   @Test
   public void testFizzBuzz() {
       Assert.assertEquals(FizzBuzz.of(3), "Fizz");
       Assert.assertEquals(FizzBuzz.of(5), "Buzz");
       Assert.assertEquals(FizzBuzz.of(15), "FizzBuzz");
       Assert.assertEquals(FizzBuzz.of(11), "11");
   }
   ```
   *Since `FizzBuzz.java` is empty or not containing any logic, compiling and running this test fails.*

2. **Green Phase:** Write the minimum code in [FizzBuzz.java](file:///D:/Susil-Study/JavaProjects/TTDDemo/src/main/java/com/simplilearn/TTDDemo/FizzBuzz.java):
   ```java
   static String of(int num) {
       if (num % 15 == 0) return "FizzBuzz";
       if (num % 3 == 0) return "Fizz";
       if (num % 5 == 0) return "Buzz";
       return String.valueOf(num);
   }
   ```
   *Running `mvn test` now passes!*

3. **Refactor Phase:** Check if the code can be simplified. Currently, the code is very simple and easy to read, so no major refactoring is needed.

---

### Example 2: LoginService
The requirements for the Login Service are:
- Maintain a collection of registered users.
- Validate a `username` and `password`.
- Return `true` if credentials match; otherwise, return `false`.

#### TDD Step-by-Step Application:
1. **Red Phase:** We write tests in [LoginServiceTest.java](file:///D:/Susil-Study/JavaProjects/TTDDemo/src/test/java/com/simplilearn/TTDDemo/LoginServiceTest.java) for both success and failure states:
   ```java
   @Test
   public void testValidLogin() {
       LoginService service = new LoginService();
       boolean result = service.login("admin", "password123");
       Assert.assertTrue(result, "User should be logged in with valid credentials");
   }

   @Test
   public void testInvalidLogin() {
       LoginService service = new LoginService();
       boolean result = service.login("admin", "wrongpassword123");
       Assert.assertFalse(result, "User should not be logged in with invalid credentials");
   }
   ```
   > [!IMPORTANT]
   > Notice that for `testInvalidLogin`, we assert `Assert.assertFalse(result)` since invalid credentials should evaluate to `false`.

2. **Green Phase:** Write the minimum code in [LoginService.java](file:///D:/Susil-Study/JavaProjects/TTDDemo/src/main/java/com/simplilearn/TTDDemo/LoginService.java) to pass the tests:
   ```java
   private Map<String, String> users = new HashMap<>();

   public LoginService() {
       users.put("admin", "password123");
       users.put("Rahul", "Rahul@123");
   }

   public boolean login(String username, String password) {
       return users.containsKey(username) && users.get(username).equals(password);
   }
   ```
   *Running the tests now passes with 100% success.*

---

## 🚀 How to Run Tests

You can execute tests via command line or using your IDE's runner.

### Command Line (Maven)
Run all TestNG test suites using the following command in the project root:
```bash
mvn test
```

Expected output:
```text
-------------------------------------------------------
 T E S T S
-------------------------------------------------------
Running TestSuite
...
Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.428 s -- in TestSuite
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
```

---

## 🏋️ Hands-On Exercise: Add a Feature using TDD

To get comfortable with TDD, let's implement a **User Registration** feature inside [LoginService](file:///D:/Susil-Study/JavaProjects/TTDDemo/src/main/java/com/simplilearn/TTDDemo/LoginService.java).

Follow these steps:

### Step 1: Write a Failing Test (Red Phase)
Open [LoginServiceTest.java](file:///D:/Susil-Study/JavaProjects/TTDDemo/src/test/java/com/simplilearn/TTDDemo/LoginServiceTest.java) and add a test method for registering a new user:

```java
@Test
public void testUserRegistration() {
    LoginService service = new LoginService();
    
    // Register a new user (the register method does not exist yet)
    boolean registrationResult = service.register("john_doe", "securePassword");
    Assert.assertTrue(registrationResult, "User registration should return true upon success");
    
    // Attempt to log in with the newly registered user
    boolean loginResult = service.login("john_doe", "securePassword");
    Assert.assertTrue(loginResult, "Newly registered user should be able to log in");
}
```

If you compile/run the tests now, they will fail to compile because the `register` method is missing. This is your **Red Phase**.

### Step 2: Implement the Code (Green Phase)
Open [LoginService.java](file:///D:/Susil-Study/JavaProjects/TTDDemo/src/main/java/com/simplilearn/TTDDemo/LoginService.java) and implement the minimal logic to make the test compile and pass:

```java
public boolean register(String username, String password) {
    if (users.containsKey(username)) {
        return false; // User already exists
    }
    users.put(username, password);
    return true;
}
```

Now, run the maven tests:
```bash
mvn test
```
The test suite should build and pass successfully! This is your **Green Phase**.

### Step 3: Refactor (Refactor Phase)
Look at [LoginService.java](file:///D:/Susil-Study/JavaProjects/TTDDemo/src/main/java/com/simplilearn/TTDDemo/LoginService.java).
- Can we handle input validation (e.g., ensure `username` or `password` is not empty or null)?
- Write tests for edge cases (e.g., registering an already existing user) to drive out more logic!

Happy coding! If you have any questions or get stuck, reach out to your team or lead.
