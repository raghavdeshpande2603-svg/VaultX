# Vault X 🔐

**Vault X** is a Linux-based personal file vault built in **Java**.

The first version focuses on one thing: **managing files and folders through a custom Java-based vault system**.

The project is intentionally kept simple so that the core system can be understood and built from scratch before adding databases, encryption, or frameworks.

---

## 🎯 What Are We Building?

Vault X is essentially a **personal digital locker on Linux**.

It provides a controlled place where files and folders can be stored and managed.

```text
User
 │
 ▼
Vault X
 │
 ▼
Linux Filesystem
 │
 ▼
~/VaultX/
```

Example:

```text
VaultX/
├── Documents/
├── Images/
├── Projects/
└── Personal/
```

The actual files are stored in the Linux filesystem.

---

## 🚀 Vault X v1

The first version will be **filesystem-only**.

### v1 includes:

* Java application
* Linux filesystem storage
* Authentication
* Startup system
* Command Manager
* Add files
* Add folders
* Search files
* List files and folders
* Remove files
* Move/copy files
* Vault status
* SSH remote access

### v1 does NOT include:

* SQL
* SQLite
* PostgreSQL
* Spring Boot
* LUKS encryption
* Cloud storage
* Web interface

The goal is to first build and understand the core system.

---

## 🏗️ Architecture

```text
                         ┌──────────────┐
                         │    Vault X   │
                         └──────┬───────┘
                                │
                                ▼
                             Startup
                                │
                                ▼
                        Authentication
                                │
                         ┌──────┴──────┐
                         │             │
                       FAIL           PASS
                         │             │
                         ▼             ▼
                       Exit      Command Manager
                                      │
                   ┌──────────────────┼──────────────────┐
                   │                  │                  │
                   ▼                  ▼                  ▼
                  Add              Search             Remove
                   │                  │                  │
                   └──────────────────┼──────────────────┘
                                      │
                                      ▼
                              Linux Filesystem
                                      │
                              ┌───────┴───────┐
                              │               │
                           Local          SSH Remote
                           Access            Access
```

---

## 🧩 Java Architecture

The project will be organized into separate components.

```text
VaultX/
│
├── src/
│   └── main/
│       └── java/
│           └── vaultx/
│               │
│               ├── Main.java
│               │
│               ├── auth/
│               │   └── AuthenticationManager.java
│               │
│               ├── cli/
│               │   └── CommandManager.java
│               │
│               ├── filesystem/
│               │   └── FileManager.java
│               │
│               ├── vault/
│               │   └── VaultManager.java
│               │
│               └── ssh/
│                   └── SSHManager.java
│
└── README.md
```

The structure can evolve as the project grows.

---

## 📁 Storage

Vault X v1 uses the **normal Linux filesystem**.

For example:

```text
/home/user/VaultX/
├── Documents/
├── Images/
├── Projects/
└── Personal/
```

Java will interact with this filesystem using the Java NIO APIs:

```text
Path
Files
```

The actual files remain normal Linux files.

There is no database involved in v1.

---

## 🖥️ Command Manager

Vault X will provide a terminal-based command system.

An initial menu could look like:

```text
================================
           VAULT X
================================

1. Status
2. Add File
3. Add Folder
4. Search
5. List Files
6. Remove
7. Move / Copy
8. SSH Access
9. Exit
```

The command structure can change as development progresses.

---

## 🌐 SSH Access

Vault X v1 will support remote access through **SSH**.

The basic architecture is:

```text
Remote Machine
      │
      │ SSH
      ▼
Linux Machine
      │
      ▼
   Vault X
      │
      ▼
Linux Filesystem
```

This allows Vault X to be accessed from another machine without turning it into a web application.

---

## 🤖 Ishika Integration

A future goal is to allow **Ishika** to interact with Vault X.

The intended architecture is:

```text
                 Ishika
                   │
                   ▼
              SSH / Bridge
                   │
                   ▼
                Vault X
                   │
                   ▼
          Linux Filesystem
```

For example:

```text
User:
"Ishika, show me the files in my vault."

Ishika:
"Your vault contains Documents, Images,
Projects and Personal."
```

Ishika will eventually act as a convenient AI interface while Vault X remains responsible for the actual file operations.

---

## 🛠️ Technology Stack

| Component            | Technology       |
| -------------------- | ---------------- |
| Programming Language | Java             |
| Operating System     | Linux            |
| File Storage         | Linux Filesystem |
| File API             | Java NIO         |
| Remote Access        | OpenSSH          |
| Interface            | Terminal / CLI   |
| Version Control      | Git              |

---

## 📚 What We Will Learn

Vault X is also a practical Java and Linux learning project.

### Java

* Classes and objects
* OOP
* Encapsulation
* Interfaces
* Polymorphism
* Collections
* Exception handling
* Enums
* Java NIO
* Streams
* `ProcessBuilder`
* Modular project architecture

### Linux

* Filesystem structure
* Paths
* File permissions
* Users and groups
* Processes
* SSH
* Shell commands
* Remote access

---

## 🗺️ Development Roadmap

```text
Phase 1
Java + Linux fundamentals
        ↓
Phase 2
Project structure
        ↓
Phase 3
Startup system
        ↓
Phase 4
Authentication
        ↓
Phase 5
Command Manager
        ↓
Phase 6
Filesystem operations
        ↓
Phase 7
SSH remote access
        ↓
Phase 8
Ishika integration
```

### Future versions

After v1 is stable, additional technologies can be introduced gradually:

```text
Vault X v1
Filesystem
    ↓
Vault X v2
SQL / SQLite
    ↓
Vault X v3
Encryption
    ↓
Vault X v4
Advanced security
    ↓
Vault X v5
Advanced Ishika integration
```

These features are intentionally **not part of v1**.

---

## 📌 Current Status

**Vault X v1 — Planning / Development**

### Current objective

> Build a Linux-based file vault in Java that can manage files and folders through a terminal interface and can be accessed remotely through SSH.

The first working milestone is:

```text
Start Vault X
      ↓
Authenticate
      ↓
Open Vault
      ↓
Add / Search / List / Remove
      ↓
Exit
```

---

## 💡 Long-Term Vision

Vault X will eventually become a personal Linux-based file management and security system.

```text
                    ┌─────────────┐
                    │    Ishika   │
                    │ AI Assistant│
                    └──────┬──────┘
                           │
                           ▼
                    ┌─────────────┐
                    │   Vault X   │
                    │    Java     │
                    └──────┬──────┘
                           │
                ┌──────────┼──────────┐
                │          │          │
              Local       SSH      Security
                │          │          │
                └──────────┼──────────┘
                           │
                           ▼
                    Linux Filesystem
```

**Vault X — Your files. Your Linux. Your vault.**
