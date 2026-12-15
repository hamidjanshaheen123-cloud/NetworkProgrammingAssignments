.
Assignment 03 – Network Programming

1. Project Description

This project is developed as part of the Network Programming course. It focuses on basic networking concepts, network models, common network protocols, DNS resolution, and network diagnostic commands.

The project includes a Java application that accepts a hostname and displays its IP addresses.

2. Project Objectives

- Understand the OSI and TCP/IP network models.
- Identify common network protocols and their purposes.
- Learn the default port numbers of network protocols.
- Understand how DNS converts domain names into IP addresses.
- Practice Java network programming using the InetAddress class.
- Use Windows network diagnostic commands.

3. Technologies and Tools

- Java Programming Language
- Eclipse IDE
- Windows Command Prompt
- GitHub

4. Network Models

This assignment includes diagrams and explanations of:

- OSI Model
- TCP/IP Model

These models explain how data moves through different layers of a computer network.

5. Network Protocols and Default Ports

The following protocols are covered in this assignment:

Protocol| Purpose| Default Port
HTTP| Transfers web pages| 80
HTTPS| Secure web communication| 443
DNS| Resolves domain names into IP addresses| 53
SMTP| Sends email messages| 25
POP3| Retrieves email messages| 110
IMAP| Accesses and manages email on a server| 143

6. Java Program – DNS Resolver

The "DNSResolver.java" program is designed to resolve a hostname into its IP addresses.

Main Features

- Accepts a hostname from the user.
- Uses "InetAddress.getAllByName()" to retrieve IP addresses.
- Displays all returned IP addresses.
- Handles unknown hostnames using "UnknownHostException".

How to Run

1. Open Eclipse IDE.
2. Open the Java project.
3. Open the "project_3" package.
4. Open "DNSResolver.java".
5. Run the program.
6. Enter a hostname such as "google.com".
7. View the IP addresses in the Console.

7. Network Diagnostic Commands

The following Windows commands were executed:

ipconfig

Displays the computer's network configuration, including IPv4 address, subnet mask, and default gateway.

nslookup google.com

Queries DNS to find the IP addresses associated with the domain name.

tracert google.com

Displays the route taken by packets to reach the destination.

Some intermediate hops may show "Request timed out". This does not necessarily mean the entire route has failed.

8. Project Structure

The repository contains the following files and folders:

- "Assignment03_Report.docx" – Complete written assignment report.
- "DNSResolver.java" – Java source code for the DNS Resolver.
- "Command_Outputs/" – Screenshots of ipconfig, nslookup, and tracert commands.
- "Program_Screenshots/" – Screenshots of successful and unsuccessful Java program tests.
- "README.md" – Project description and documentation.

9. Evidence and Testing

The following test evidence is included in this repository:

- ipconfig command output.
- nslookup google.com output.
- tracert google.com output.
- Java program output for google.com.
- Java error output for an invalid hostname.

All screenshots are available in the corresponding folders.

10. Conclusion

This assignment provided practical experience with basic networking concepts, network protocols, DNS resolution, Java network programming, and Windows network diagnostic commands.

The Java DNS Resolver demonstrates how a hostname can be converted into IP addresses using Java's networking library.

11. Student Information

- Student Name: Hamid Noori
- Course: Network Programming
- Instructor: Roheed Khaliqyar
- Assignment: 03
