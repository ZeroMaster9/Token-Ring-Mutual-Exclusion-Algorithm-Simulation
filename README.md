# Token Ring Mutual Exclusion Algorithm Simulation

A Java simulation of the token ring algorithm for distributed mutual exclusion. A token passes between clients over UDP, and only the client that holds the token may send data to the server.

## How it works

- `Server/TokenServer.java` listens on UDP port 8000 and prints every message it receives.
- `Client/Client.java` runs a client. When it holds the token it asks whether you want to enter data, sends it to the server, then passes the token on.
- `Client/TokenClient.java` and `Server/Server.java` hold the UDP send and receive logic.

The report (`Ahmed217380-Assignment1.docx`) and the screenshots in this repository show a sample run.

## Requirements

Java 17 and Maven 3.

## Build and run

```bash
cd Token-Ring_Mutual_Exclusion_Algorithm_Simulation
mvn compile

# terminal 1
java -cp target/classes Server.TokenServer

# terminal 2
java -cp target/classes Client.Client
```

The generated `TokenRing_Mutual_Exclusion_Algorithm_Simulation` class only prints "Hello World!" and is not the entry point.

## License

Unlicense. See `LICENSE`.
