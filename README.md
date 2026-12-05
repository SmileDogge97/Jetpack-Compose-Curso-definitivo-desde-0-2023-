# Jetpack Compose: From Zero to Professional

[Español](README.es.md) | **English**

## Overview

This repository documents my progress through Udemy's [Jetpack Compose: Desde 0 a profesional](https://www.udemy.com/course/jetpack-compose-desde-0-a-profesional/). It brings together Android Studio projects, practical exercises, Spanish-language notes, and supporting resources from the course.

The commit history often refers to individual course videos, making it possible to follow how the examples developed over time. The projects are organized as independent course sections rather than as one application.

## Repository contents

| Folder or file | Description |
| --- | --- |
| `Seccion 1 Introduccion a Compose/` | An introductory Compose project with a basic screen and the initial app structure. |
| `Seccion 1 introduccion  a compose 2025/` | A refreshed introductory project, kept separately from the original version. |
| `Seccion 2 Layouts en Jetpack Compose/` | A Compose catalog with examples covering layouts, constraints, navigation, lists and grids, dialogs, sliders, Scaffold, and animations. |
| `Seccion 13 Login Basico - Instagram/` | An Instagram-inspired login project that progresses from screen design and interaction to MVVM, Retrofit, dependency injection with Hilt, and Clean Architecture concepts. |
| `Seccion14Twitter/` | A Twitter-inspired interface exercise from the course. |
| `Seccion 18 Material 3 - Componentes/` | The `M3Catalog` project, used to explore Material 3 components. |
| `Seccion 23 APP Tareas/` | A task-management app with create, update, and delete flows, Room persistence, repositories, use cases, StateFlow, and Hilt. |
| `Seccion 25 UI Testing/` | Compose UI testing examples, including finders, actions, assertions, and dialog tests. |
| `Recursos/` | Reference links, design guidance, project archives, and supporting assets such as superhero images and Twitter icons. It also contains supplementary Instagram, task-app, login, dialog, and UI-testing materials. |
| `Notas jetpack compose.docx` | Course notes in Word format. |
| `Certificado Jetpack compose Curso definitivo desde 0.pdf` | Course certificate. |

Most section folders contain standalone Gradle projects. Open the specific project folder in Android Studio rather than treating the repository root as a single app. Since the examples were built at different stages of the course, their Gradle configuration and dependencies may vary.

## Course outline

The following outline synthesizes the topics represented by the source files and commit history; it is not a claim that every lesson or exercise from the course is included.

1. **Compose foundations** — project setup, composables, text, and the fundamentals of declarative UI.
2. **Layouts and state** — arranging content, managing UI state, state hoisting, and building interactive screens.
3. **Inputs and core components** — text fields, buttons, images, icons, progress indicators, switches, checkboxes, and radio buttons.
4. **Material components and screen structure** — cards, badges, menus, sliders, dialogs, snackbars, app bars, drawers, floating action buttons, and Scaffold.
5. **Collections and navigation** — scrollable lists and grids, sticky headers, and navigation with required or optional arguments.
6. **Animations** — color, size, and visibility transitions, including `Crossfade`.
7. **App architecture and data** — ViewModels, MVVM, LiveData and Flow-based state, Retrofit, repositories, use cases, Hilt, and Clean Architecture concepts.
8. **Persistence and task management** — Room, reactive task lists, and create, update, and delete operations.
9. **UI testing** — finding Compose nodes, performing actions, checking assertions, and testing dialogs.

## Working with the examples

The projects are learning exercises, not a single production application. Use the section names and commit history to find a topic or follow the course progression. Supporting files and archives are grouped under `Recursos/`.
