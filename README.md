<div align="center">

# ☕ Java SE 17 — Part 14: File & Stream Operations

### Master Path, Files, I/O streams, serialization, the console & file searches and prepare for the OCP 1Z0-829 certification

**Source code for the video course by _ADC with Mounir_**

[![Java](https://img.shields.io/badge/Java-SE%2017-58A6FF?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/17/)
[![YouTube](https://img.shields.io/badge/Watch%20on-YouTube-FF0000?style=for-the-badge&logo=youtube&logoColor=white)](https://tinyurl.com/java17fundamental)

</div>

---

## 📖 About this repository

This repository contains **all the code examples** shown in **Part 14 — File & Stream Operations** of the *Java SE 17 Full Course* on the **ADC with Mounir** YouTube channel.

Every folder matches one video. Open the folder, follow along with the video, run the code, break it, fix it — that is the fastest way to really learn Java.

All examples are built around the same **streaming-platform project** as the rest of the course (catalog, player, ratings, recommendations…), so every file has a real job: the downloads folder is tidied, a watch history is saved line by line, a profile is frozen on the disk, and an old subtitle gets its accents back.

---

## 🎯 Who is this for?

| | Profile | How to use this repo |
|---|---|---|
| 🟢 | **Learners who finished Parts 1 to 13** — comfortable with exceptions, lambdas and streams | Follow the folders in order, one video at a time |
| 🔵 | **Developers coming from JavaScript, Python, C# or Kotlin** | Jump to the topics you need — `Path`, `Files` and the wrapping of I/O streams are specific to Java |
| 🟠 | **OCP 1Z0-829 candidates** | Focus on the 🎓 exam traps and practice questions in each video — `resolve` vs `relativize`, `File` vs `Files`, wrapping streams, `transient` and `walk` vs `find` are heavily tested |

---

## 🗂️ Course content

| # | Folder | Video topic | What you'll learn | Status |
|:-:|---|---|---|:-:|
| 1 | `Part_14_1_File_Stream_Operations` | **Telling Java where your files live** | `File`, `Path`, absolute and relative paths, symbolic links, `Path.of`, `toFile` and `toPath` | ✅ |
| 2 | `Part_14_2_File_Stream_Operations` | **Exploring and organizing your files** | `Files`, `resolve`, `relativize`, `normalize`, creating, copying, moving, deleting and comparing files | ✅ |
| 3 | `Part_14_3_File_Stream_Operations` | **How data flows in and out of Java** | Bytes or characters, input or output, charsets, low-level and high-level streams, wrapping | ✅ |
| 4 | `Part_14_4_File_Stream_Operations` | **Getting text in and out of a file** | `BufferedReader`, `FileWriter`, append, `flush`, `PrintWriter`, `Files.lines` vs `readAllLines` | ✅ |
| 5 | `Part_14_5_File_Stream_Operations` | **Saving whole objects to a file** | `Serializable`, `ObjectOutputStream`, `ObjectInputStream`, `transient`, `serialVersionUID` | ✅ |
| 6 | `Part_14_6_File_Stream_Operations` | **Talking with the person at the keyboard** | `System.in`, `System.out`, `System.err`, `Console`, `readPassword` | ✅ |
| 7 | `Part_14_7_File_Stream_Operations` | **Rewind, inspect and search your files** | `mark`, `reset`, `skip`, `BasicFileAttributes`, `Files.walk` and `Files.find` | ✅ |
| 8 | `Part_14_8_File_Stream_Operations` | **Your map of the file toolbox** | All the file classes on one map, the bridges `InputStreamReader` and `OutputStreamWriter`, `transferTo` | ✅ |
| 9 | NO LABS (see the video) | **Chapter Review & Practice Questions** | Summary, exam essentials and OCP-style practice questions | ✅ |

> ✅ Available · 🔜 Coming soon — the repo is updated as new videos are released.

---

## 🎓 OCP 1Z0-829 objectives covered

- **Using Java I/O API**
  - Read and write console and file data using I/O Streams
  - Serialize and de-serialize Java objects
  - Create, traverse, read, and write `Path` objects and their properties using the `java.nio.file` API

---

## 🛠️ Prerequisites

- **JDK 17** installed ([Eclipse Temurin](https://adoptium.net/) or [Oracle JDK](https://www.oracle.com/java/technologies/downloads/#java17))
- A code editor — the course uses **VS Code** with the *Extension Pack for Java*, but any IDE works (IntelliJ IDEA, Eclipse…)
- The **basics of Java**: syntax (covered in [Part 1](https://github.com/adcwithmounir/Java17_Part_1_Fundamentals_Core_Syntax)), lambdas (covered in [Part 8](https://github.com/adcwithmounir/Java17_Part_8_Functional_Programming)), streams (covered in [Part 10](https://github.com/adcwithmounir/Java17_Part_10_Data_Processing_Pipelines)) and exceptions with try-with-resources (covered in [Part 11](https://github.com/adcwithmounir/Java17_Part_11_Error_Handling_I18n))

Check your installation:

```bash
javac -version   # should print 17.x
java  -version   # should print 17.x
```

---

## 🚀 Getting started

```bash
# 1. Clone the repository
git clone https://github.com/adcwithmounir/Java17_Part_14_File_Stream_Operations.git
cd Java17_Part_14_File_Stream_Operations

# 2. Open the folder of the video you are watching
cd Part_14_1_File_Stream_Operations
```

Each folder is independent. Compile and run the class with the `main` method (its name is shown in the video), for example in `Part_14_1_File_Stream_Operations`:

```bash
javac MovieFinder.java
java MovieFinder
```

> The programs create their small files and folders in the folder where you run them, and delete them at the end. On Windows, the paths are printed with `\` instead of `/`. That is normal, and it is one of the lessons of this part.

---

## 📺 Watch the course

| Resource | Link |
|---|---|
| 📃 Part 14 playlist | [Java SE 17 (Part 14) File & Stream Operations](https://www.youtube.com/playlist?list=PLbJTvi4WR4V8) |
| 📃 Part 1 playlist (start here if you're new) | [tinyurl.com/java17fundamental](https://tinyurl.com/java17fundamental) |
| 📃 All the course playlists | [youtube.com/@ADCWithMounir/playlists](https://www.youtube.com/@ADCWithMounir/playlists) |
| 💻 Source code (this repo) | [github.com/adcwithmounir/Java17_Part_14_File_Stream_Operations](https://github.com/adcwithmounir/Java17_Part_14_File_Stream_Operations) |

---

## 🧭 Course roadmap

This repository is **Part 14** of a complete Java SE 17 course. Each part has its own repository.

| Part | Topic | Status |
|:-:|---|:-:|
| 1 | [Java Fundamentals / Core Syntax](https://github.com/adcwithmounir/Java17_Part_1_Fundamentals_Core_Syntax) | ✅ |
| 2 | [Expressions & Computations](https://github.com/adcwithmounir/Java17_Part_2_Expressions_Computations) | ✅ |
| 3 | [Control Flow & Conditionals](https://github.com/adcwithmounir/Java17_Part_3_Control_Flow_Conditionals) | ✅ |
| 4 | [Essential Java Libraries](https://github.com/adcwithmounir/Java17_Part_4_Essential_Java_Libraries) | ✅ |
| 5 | [Functions & Parameters](https://github.com/adcwithmounir/Java17_Part_5_Functions_Parameters) | ✅ |
| 6 | [Object-Oriented Basics](https://github.com/adcwithmounir/Java17_Part_6_Object_Oriented_Basics) | ✅ |
| 7 | [Interfaces & Abstract Types](https://github.com/adcwithmounir/Java17_Part_7_Interfaces_Abstract_Types) | ✅ |
| 8 | [Functional Programming](https://github.com/adcwithmounir/Java17_Part_8_Functional_Programming) | ✅ |
| 9 | [Data Structures & Type Safety](https://github.com/adcwithmounir/Java17_Part_9_Data_Structures_Type_Safety) | ✅ |
| 10 | [Data Processing Pipelines](https://github.com/adcwithmounir/Java17_Part_10_Data_Processing_Pipelines) | ✅ |
| 11 | [Error Handling & i18n](https://github.com/adcwithmounir/Java17_Part_11_Error_Handling_I18n) | ✅ |
| 12 | [Java Module System (JPMS)](https://github.com/adcwithmounir/Java17_Part_12_Java_Module_System) | ✅ |
| 13 | [Multithreading & Parallelism](https://github.com/adcwithmounir/Java17_Part_13_Multithreading_Parallelism) | ✅ |
| 14 | [File & Stream Operations](https://github.com/adcwithmounir/Java17_Part_14_File_Stream_Operations) | ✅ |
| 15 | [Database Connectivity](https://github.com/adcwithmounir/Java17_Part_15_Database_Connectivity) | ✅ |

> ✅ Available · 🚧 In progress · 🔜 Coming soon

---

## 📚 Recommended reading

This course is inspired by, and complements, the official study guide:

> **OCP Oracle Certified Professional Java SE 17 Developer Study Guide: Exam 1Z0-829**
> Scott Selikoff & Jeanne Boyarsky — Sybex

The course does not replace the book. All code, explanations and practice questions in this repository are original.

---

## 🤝 Contributing

Found a typo, a bug, or have an idea for a better example?
Feel free to [open an issue](https://github.com/adcwithmounir/Java17_Part_14_File_Stream_Operations/issues) or submit a pull request. Questions about the videos are welcome in the YouTube comments too.

---

## 📄 License

This project is licensed under the [MIT License](./LICENSE) — use the code freely to learn and practice.

---

<div align="center">

**⭐ If this repository helps you learn Java, give it a star — it helps other learners find it!**

Made with ☕ by **ADC with Mounir**

</div>
