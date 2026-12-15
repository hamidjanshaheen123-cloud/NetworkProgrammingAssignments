Assignment05

Java Network Connection Tester Assignment 05 - Network Connection Tester

Project Description

This project is developed as part of the Network Programming course. It is a Java console application built to test TCP network connectivity to a target host and port within a specified timeout in milliseconds.

Student Information

- Student Name: Hamid Noori
- Lecturer Name: Roheed Khaliqyar
- Project Name: Assignment05
- Package Name: project_5
- Java Class: NetworkConnectionTester.java

Technologies Used

- Java Programming Language
- Java Networking (java.net)
- Eclipse IDE

Main Features

- Enter a hostname (such as localhost or example.com).
- Enter a port number (0 - 65535).
- Enter a timeout in milliseconds.
- Validate port numbers and timeout values.
- Resolve hostnames to IP addresses using InetAddress.
- Test TCP socket connections with a timeout using try-with-resources.
- Display clear user messages under [User Info].
- Display technical diagnostic details and stack traces under [Developer Diagnostic].

Testing

The application was tested across failure scenarios, including an unknown hostname (UnknownHostException), a connection refused on a closed port (ConnectException), and an invalid port number outside the allowed range (IllegalArgumentException).

Files Included

- "NetworkConnectionTester.java" - Java source code.
- "Assignment05_Report.docx" and "Assignment05_Report.pdf" - Project reports.
- Screenshots of tested failure scenarios.

Conclusion

This project demonstrates how to test TCP network connections in Java, validate user inputs, manage network resources safely, and handle connection and resolution errors cleanly.

Prepared by: Hamid Noori
