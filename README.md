# PocketFlow-Android

PocketFlow is a modern finance tracker Android app built with **Kotlin**, **Jetpack Compose**, **MVVM**, and **Room Database**.  
It allows users to add, manage, and track income and expenses with a clean and modern interface.

## Features

- Add income and expense transactions
- Save transactions locally with Room Database
- View all transactions in the history screen
- Delete saved transactions
- See total balance, total income, and total expense on the home screen
- View recent transactions
- Check financial statistics and category-based summaries
- Modern UI built with Jetpack Compose
- MVVM architecture for clean and scalable code structure

## Tech Stack

- **Kotlin**
- **Jetpack Compose**
- **MVVM Architecture**
- **Room Database**
- **Navigation Compose**
- **Material 3**

## Screens

- **Home**
  - Total balance
  - Income and expense summary
  - Recent transactions

- **Add Transaction**
  - Add a new income or expense
  - Select transaction type
  - Enter amount, title, category, and note

- **History**
  - View all saved transactions
  - Delete transactions

- **Stats**
  - Total balance
  - Total income
  - Total expense
  - Transaction count
  - Category summary

## Architecture

This project follows the **MVVM** architecture pattern:

- **UI Layer** → Compose screens
- **ViewModel Layer** → manages UI-related data
- **Repository Layer** → handles data operations
- **Local Data Layer** → Room Database, DAO, Entity

## Project Structure

```bash
com.ahmetyasar.pocketflow
├── data
│   ├── local
│   │   ├── dao
│   │   ├── database
│   │   └── entity
│   └── repository
├── ui
│   ├── components
│   ├── navigation
│   ├── screens
│   └── theme
├── viewmodel
└── util




Getting Started

Clone the repository:

git clone https://github.com/ahmetyasar-dev/PocketFlow-Android.git

Open the project in Android Studio

Sync Gradle files

Run the app on an emulator or physical Android device


Future Improvements

Edit/update transactions

Better UI polish and animations

Dark mode improvements

Charts for statistics

Filter and search transactions

Export data feature

Author

Developed by Ahmet Yasar