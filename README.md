
# Chat App with Socket Programming

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Networking](https://img.shields.io/badge/Networking-Socket_Programming-blue?style=for-the-badge)
![Concurrency](https://img.shields.io/badge/Concurrency-Multithreading-success?style=for-the-badge)

## 📌 Project Overview
A real-time console chat application where multiple clients can connect to a central server to exchange public messages, send private messages, and manage usernames using plain TCP sockets. 

This project was built to demonstrate core backend and networking concepts, acting as a functional simulation of a multi-client communication system.

## 🏢 Industry Relevance
Networked applications are the backbone of modern systems. This project demonstrates essential backend engineering skills, including:
* **Concurrency:** Managing multiple users simultaneously using Java Multithreading.
* **Sockets:** Establishing reliable, two-way communication over a network.
* **Message Protocols:** Routing public broadcasts and private messages.
* **Robust Error Handling:** Ensuring the server does not crash upon sudden client disconnects.

Similar concepts are utilized in live support applications, multiplayer games, distributed systems, and real-time notification platforms.

## 🚀 Features
* **Multi-Client Support:** Connect multiple users to a single central server.
* **Real-Time Broadcasting:** Send and receive messages instantly across all connected clients.
* **Private Messaging:** Direct messages to specific users using the `@username message` format.
* **User Notifications:** Automated system alerts for when users join or leave the chat.
* **Graceful Disconnects:** Users can safely exit the chat, and the server automatically cleans up inactive threads.

## 🛠️ Tech Stack & Java Concepts Used
* **Language:** Java
* **Networking:** `Socket`, `ServerSocket`
* **I/O Streams:** `InputStream`, `OutputStream`, `BufferedReader`, `PrintWriter`
* **Concurrency:** `Thread`, `Runnable`, `synchronization`
* **Data Structures:** `CopyOnWriteArraySet` (Thread-safe collections)

## 📂 Folder Structure
```text
Java-Chat-App-Socket-Programming/
│
├── src/
│   ├── server/
│   │   ├── ChatServer.java
│   │   └── ClientHandler.java
│   └── client/
│       └── ChatClient.java
├── README.md
└── .gitignore

```

## 💻 How to Run Locally

### 1. Clone the Repository

```bash
git clone [https://github.com/yourusername/Java-Chat-App-Socket-Programming.git](https://github.com/yourusername/Java-Chat-App-Socket-Programming.git)
cd Java-Chat-App-Socket-Programming

```

### 2. Compile the Code

Navigate into the `src` directory and compile both the server and client files:

```bash
cd src
javac server/*.java
javac client/*.java

```

### 3. Start the Server

In your terminal, run the server. It will begin listening on port `5000`:

```bash
java server.ChatServer

```

### 4. Start Clients

Open multiple new terminal windows to simulate multiple users. In each new window, navigate to the `src` folder and run:

```bash
java client.ChatClient

```

## 🎮 Usage Guide / Commands

* **Setting a Username:** Upon connecting, the system will prompt you to enter a unique username.


* **Public Chat:** Simply type your message and press `Enter` to broadcast to everyone.


* **Private Message:** Type `@username` followed by your message (e.g., `@Alice Hey, how are you?`) to send a private direct message.


* **Disconnect:** Type `/quit` to safely disconnect from the server.



## 🧠 Learning Outcomes

Building this project solidified my understanding of client-server architecture, the Java memory model with multithreading, thread safety when manipulating shared resources (like active user lists), and the handling of blocking I/O operations.

```

```