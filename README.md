# HabitTracker

A modern native Android habit-tracking application built with **Kotlin**, **Jetpack Compose**, and **Material 3 Expressive**.

HabitTracker helps users build consistent daily routines, track their progress, maintain streaks, and develop better habits through a clean, intuitive Android experience.

## ✨ Project Vision

Build a production-quality Android application while learning modern and traditional Android development concepts through practical implementation.

## 🎨 Design Philosophy

The application will follow Google's **Material 3 Expressive** design principles.

- Expressive typography and visual hierarchy.
- Dynamic color support.
- Rounded shapes and expressive components.
- Smooth animations and transitions.
- Consistent Material Symbols iconography.
- Light and dark themes.
- Accessible layouts and touch targets.

All icons will follow the Material Symbols design language. We will avoid mixing unrelated icon libraries.

## 🚀 Planned Features

- [ ] Home dashboard
- [ ] Create, edit and delete habits
- [ ] Daily habit completion tracking
- [ ] Daily and weekly progress
- [ ] Habit streak tracking
- [ ] Habit history and calendar
- [ ] Statistics and achievements
- [ ] User profile
- [ ] Habit reminders and notifications
- [ ] Dark and light themes

## 🛠️ Technology Stack

| Category | Technology |
|---|---|
| Language | Kotlin |
| IDE | Android Studio |
| UI Toolkit | Jetpack Compose |
| Design System | Material 3 Expressive |
| Icons | Material Symbols |
| Architecture | MVVM |
| State Management | StateFlow, LiveData |
| Asynchronous Programming | Kotlin Coroutines |
| Local Database | Room |
| Networking | Retrofit |
| Background Tasks | WorkManager |
| Navigation | Navigation Compose |
| Build System | Gradle |

## 🏗️ Architecture

The application will follow a clean, maintainable architecture using MVVM and the Repository pattern.

```text
HabitTracker/
├── app/
│   └── src/main/
│       ├── java/com/habittracker/app/
│       │   ├── data/
│       │   │   ├── local/
│       │   │   ├── remote/
│       │   │   └── repository/
│       │   ├── domain/
│       │   ├── ui/
│       │   │   ├── theme/
│       │   │   ├── components/
│       │   │   ├── home/
│       │   │   ├── habits/
│       │   │   ├── statistics/
│       │   │   └── profile/
│       │   ├── navigation/
│       │   └── MainActivity.kt
│       └── res/
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

*The architecture will evolve as features are implemented.*

## 📚 Android Learning Roadmap

This project will also serve as a practical Android interview preparation project.

### Phase 1 — Android Fundamentals
- Android project structure
- Activity and lifecycle
- Context and Application Context
- Fragment and lifecycle

### Phase 2 — Navigation
- Intents
- Navigation Component
- Navigation between screens

### Phase 3 — Architecture
- ViewModel and ViewModel lifecycle
- MVVM architecture
- Repository pattern
- LiveData vs StateFlow
- ViewModelScope

### Phase 4 — API Integration
- Retrofit
- Kotlin Coroutines
- Flow and StateFlow
- Loading, Success and Error states
- Error handling

### Phase 5 — Background Processing
- Services
- Broadcast Receivers
- WorkManager
- Background execution

### Phase 6 — Device Integration
- Runtime permissions
- Notifications
- Android system APIs

### Phase 7 — Build and Release
- Gradle
- APK and AAB
- R8 and ProGuard
- Release configuration

### Phase 8 — Performance and Debugging
- Memory management
- Performance optimization
- Logcat
- Breakpoints and Debugger
- Layout Inspector
- Database Inspector
- Network Inspector
- Android Profiler
- Security best practices

### Phase 9 — React Native Integration
- Native Android integration
- React Native Native Modules
- TurboModules
- Android internals

## 🐛 Debugging Philosophy

Debugging is part of the development process.

We will intentionally investigate and fix issues involving:

- Application crashes.
- Lifecycle-related bugs.
- Incorrect UI state.
- API failures.
- Database inconsistencies.
- Memory leaks.
- Main-thread blocking.
- Performance problems.

## 🎯 Project Goals

1. Build a polished native Android application.
2. Understand Android architecture and application lifecycle.
3. Gain practical Kotlin and Android development experience.
4. Learn debugging and performance optimization.
5. Prepare for senior Android and React Native developer interviews.
6. Understand how native Android functionality integrates with React Native.

## 📌 Project Status

**Status:** Initial development

Features and architecture will be implemented incrementally.

---

Built with Kotlin ❤️ and Material 3 Expressive.
