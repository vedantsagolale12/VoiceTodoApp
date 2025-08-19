# 🎙️ Whispr – Voice Controlled To-Do App

Whispr is a **minimal voice-powered To-Do list application** built with **Kotlin**, **Jetpack Compose**, **Clean Architecture**, and **Hilt (Dependency Injection)**.  
It allows users to **add, view, and manage tasks using speech recognition** with a clean and modern UI.

---

## ✨ Features
- 🎤 **Voice Recognition** – Add tasks by speaking instead of typing.  
- 📝 **Task List** – View all your todos in a simple and friendly UI.  
- ✅ **Mark Complete** – Check off tasks when done.  
- ♻️ **Clean Architecture** – Separation of concerns (Domain, Data, Presentation).  
- ⚡ **Dependency Injection** – Powered by Hilt.  
- 🎨 **UI with Jetpack Compose** – Declarative, modern, and Material 3 ready.  

---

## 🏗️ Project Architecture

This app follows **Clean Architecture** with three layers:
```
📂 com.example.whispr
├── 📂 core → Shared utilities, constants
├── 📂 data → Repository implementations, local storage
├── 📂 domain → Entities (Task), Use Cases (AddTask, GetTasks, etc.)
├── 📂 di → Hilt dependency modules
├── 📂 presentation → Compose UI (screens, viewmodels, MainActivity)
└── 📄 WhisprApp.kt → Application class with @HiltAndroidApp
```


---

## 🖼️ Flow Diagram

```mermaid
flowchart TD
    A[🎙️ User Speaks] --> B[SpeechRecognizer API]
    B --> C[Presentation Layer - ViewModel]
    C --> D[Domain Layer - AddTask UseCase]
    D --> E[Data Layer - TaskRepository]
    E --> F[Local DB / In-Memory Storage]
    F --> G[ViewModel Updates State]
    G --> H[Jetpack Compose UI Updates]
    H --> I[📝 Task Appears in To-Do List]

```
---

## Screenshot

<img width="1920" height="1080" alt="Voice To-do App" src="https://github.com/user-attachments/assets/749557f4-0366-4e6f-82a5-7023504842b1" />

---

## 🚀 Tech Stack
- Language: Kotlin
- UI: Jetpack Compose (Material 3)
- DI: Hilt
- Architecture: Clean Architecture + MVVM
- Speech Recognition: Android SpeechRecognizer API
---
  

## ⚙️ Setup & Installation

- Clone the repo:
  https://github.com/vedantsagolale12/VoiceTodoApp.git
- Open in Android Studio (latest version).
- Sync Gradle and run on an emulator / physical device.
- Grant microphone permission for speech input.

## 🛠️ Future Improvements

- 🌐 Cloud sync with Firebase/Room DB.
- 🗣️ Multilingual voice recognition.
- 🔔 Task reminders & notifications.
- 🎨 Dark mode toggle.

## 📜 License

This project is licensed under the MIT License.
Feel free to use and modify for your own learning 🚀















