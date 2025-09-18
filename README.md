```markdown
# PracticeAPI

> Learning & improving REST API automation using RestAssured

---

## 🧰 What's Inside

This repository is for practicing and mastering API automation using **Java + RestAssured**.  
You'll find sample tests, utility classes, and configurations to help build a robust API testing foundation.

---

## 🔍 Features & Scope

- REST API requests: CRUD operations (**GET, POST, PUT, DELETE**)  
- Authentication handling (**Bearer / JWT tokens**)  
- Validation of:
  - Status codes  
  - Headers  
  - JSON schema  
  - Response body data  
- Reusable utility/helper methods (e.g., parsing JSON, request specs)  
- **Maven** for build and dependency management  
- Organized project structure for maintainability  

---

## 🛠️ Tech Stack

| Category        | Tools / Technologies            |
|-----------------|---------------------------------|
| Language        | Java                            |
| API Testing     | RestAssured                     |
| Build Tool      | Maven                           |
| Version Control | Git                             |
| Practices       | Assertions, JSON schema, DDT    |

---

## 📁 Project Structure

```

PracticeAPI/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── utils/              ← Helper classes (e.g., request specs, JSON parsing)
│   ├── test/
│   │   └── java/
│   │       └── tests/              ← Test classes for specific endpoints/scenarios
├── pom.xml                         ← Maven config with dependencies
├── .gitignore                      ← Ignored files/folders

````

---

## 🚀 How to Run

1. **Clone the repository**
   ```bash
   git clone https://github.com/RushiiPatil/PracticeAPI.git
````

2. **Navigate to the project directory**

   ```bash
   cd PracticeAPI
   ```

3. **Execute tests with Maven**

   ```bash
   mvn clean test
   ```

---

## ✅ Key Learnings

* Structuring API automation projects for clarity
* Managing authentication tokens (JWT / Bearer)
* Validating JSON schema and response content
* Handling negative test scenarios (error codes, invalid inputs)
* Writing reusable utility/helper classes

---

## 📂 Planned Enhancements

* Add environment configs (**dev/staging/prod**)
* Integrate reporting tools (**Allure / Extent Reports**)
* Introduce data-driven tests
* Setup CI/CD pipeline for automated execution
* Add performance/load testing layer

---

## 📫 Contact / Contribute

💡 Found an issue or have suggestions? Open an issue or raise a pull request.

Thanks for checking this out! 🚀

---

⭐ Happy Testing!
**Rushikesh Patil**

```
