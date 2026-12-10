# PocketPlan

**A personal finance and budget planning Android application built with Java.**

PocketPlan is an Android application designed to help users organize their monthly income by allocating money to customizable budget categories.

## Project Status

🚧 Currently under development.

## MVP Features

- Register and manage monthly income.
- Create customizable budget categories.
- Allocate money using fixed amounts or percentages of monthly income.
- View total allocated income and remaining balance.
- Validate budget allocations and detect when the total exceeds available income.
- Edit and delete existing categories.
- Store data locally between application sessions.

## Tech Stack

- **Language:** Java
- **Platform:** Android
- **UI:** XML, Material Design
- **Architecture:** MVVM
- **Database:** Room (SQLite)
- **UI Components:** RecyclerView
- **Architecture Components:** ViewModel and LiveData
- **Testing:** JUnit

## Technical Decisions

- **Room:** Provides structured local data persistence using SQLite.
- **MVVM:** Separates the user interface from business logic and data management.
- **Money representation:** Monetary values will be stored as integer cents (`long`) to avoid floating-point precision issues.
- **Git workflow:** Feature branches, pull requests, issues and versioned releases.

## Project Structure

The application will be organized into separate layers for the user interface, business logic and data management.

Detailed architecture documentation will be added as development progresses.

## Getting Started

Setup and execution instructions will be added once the initial application structure is available.

## Roadmap

- [x] Repository initialization
- [ ] Android project setup
- [ ] Database implementation
- [ ] Income management
- [ ] Category management
- [ ] Budget calculation
- [ ] Unit testing
- [ ] Initial stable release

## License

This project is licensed under the MIT License. See the `LICENSE` file for details.

---

Developed as a personal portfolio project to demonstrate Android development, Java programming, software architecture and GitHub project management.
