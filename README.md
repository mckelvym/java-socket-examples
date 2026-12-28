# Java Socket Examples

## About

Java 6 TCP and UDP socket client and server examples from August 2009.

## Context

These examples are from the start of Internet Application Protocols (CMPS 598). The class projects are in [internet-application-protocols-cmps598](https://github.com/mckelvym/internet-application-protocols-cmps598).

All programs use port 8808 on `localhost`.

## UDP

- [`UDPSocketServer`](src/UDPSocketServer.java) receives one 256-byte packet, prints its data, and sends the packet back to the sender.
- [`UDPSocketClient`](src/UDPSocketClient.java) sends one 256-byte packet to the server, receives the reply, and prints its data.

Known limitation:

- The client does not put data in the packet. Thus both programs print an empty message.

## TCP

- [`TCPSocketServer`](src/TCPSocketServer.java) accepts one connection, opens the input and output streams, and closes them.
- [`TCPSocketClient`](src/TCPSocketClient.java) connects to the server, opens the streams, and closes them.

Known limitation:

- The TCP programs do not send or receive data.

## Main

[`Main`](src/Main.java) starts the UDP server.

1. Compile the programs: `javac -d bin src/*.java`.
2. Start the server: `java -cp bin Main`.
3. In a different terminal, start the client in a small program that calls `new UDPSocketClient()`.

Known limitation:

- The client classes have no `main` method. To start a client, you must create its object from your own code.
