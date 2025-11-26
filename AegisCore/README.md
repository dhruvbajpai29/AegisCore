# Aegis Core 🛡️

A lightweight, **Host-based Intrusion Detection System (HIDS)** prototype built with Java.

## 🚀 Overview
Aegis Core is designed to detect **ransomware-like behavior** (e.g., rapid bulk file encryption or deletion) in real-time. Unlike traditional signature-based antivirus tools, Aegis uses **heuristic analysis** to flag anomalous filesystem activity.

## 🛠️ Tech Stack
* **Language:** Java
* **Core API:** Java NIO `WatchService` (Event-driven architecture)
* **Logic:** Heuristic Thresholding (Time-window based event counting)

## ⚡ Key Features
* **Real-time Monitoring:** Low-latency tracking of file Creation, Modification, and Deletion.
* **Heuristic Detection:** Automatically flags rapid bursts of write operations ( > 3 ops/sec).
* **Lightweight:** Uses native OS filesystem events instead of heavy polling.

## 📦 Usage
1. Compile: `javac src/AegisCore.java`
   2. Run: `java -cp src AegisCore`