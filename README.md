# Task Card App (Jetpack Compose)

## 📌 Overview
This project is a simple single-screen Android application that demonstrates basic UI development using **Jetpack Compose** in Kotlin.

The app displays an interactive **task card** that allows to mark a task as completed and track interaction count. It is a minimal (training) example of state management and UI updates in Android application.

---

## 🚀 Features

- 📋 **Task Card UI**
    - Displays a task name: *"Learn mobile development"*
    - Shows task priority (*High*)
    - Includes a visual priority indicator (colored circle)

- 🔘 **Toggle Button**
    - Button switches between:
        - `Mark as done` (**purple** color)
        - `Cancel` (**red** color)
    - Updates task completion state on each click

- ✅ **Task State Handling**
    - When marked as done:
        - Task text becomes **gray**
        - Task text is **crossed out**
        - Status indicator changes from 🔴 to ✅
        - Priority indicator change color of circle to **gray**
        - 

- 🔢 **Click Counter**
    - Displays number of button clicks
    - Updates dynamically: `Clicked times: N`

---

## 🧠 State Management

The application uses **Jetpack Compose state**:

```kotlin
var isDone by remember { mutableStateOf(false) }
var clickCount by remember { mutableStateOf(0) }