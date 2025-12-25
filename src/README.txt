Name: Rumejsa Aliu
Student ID: 1008140

Assigned Topic: Password Manager

Project Description:
This project is a Java console-based Password Manager application designed to demonstrate the practical application of Object-Oriented Programming (OOP) principles.
The system allows users to securely manage credentials for different purposes (websites, databases, and general services) while supporting multiple user roles such as administrators and normal users.

Requirements:
JDK version 8 or higher
IDE such as IntelliJ

Run the application:
go to the Main file, and follow whatever IDE youre using, for IntelliJ, press the green triangle on the top right corner.

System Architecture and Design Explanation:

The system is designed using a layered and object-oriented architecture that separates responsibilities across multiple classes.

At the core of the system is the abstract class User, which represents a generic system user. It defines common attributes and behaviors shared by all users, such as identification and authentication logic. The classes Admin and NormalUser inherit from User, forming an inheritance hierarchy that demonstrates the “is-a” relationship. This design allows runtime polymorphism, where a User reference can point to either an Admin or a NormalUser, and the correct behavior is determined at runtime.

Credential management is modeled through the abstract class Credential, which represents a generic stored credential. Specialized credential types such as WebCredential, DatabaseCredential, and GeneralCredential extend this class. This inheritance structure allows the system to treat all credentials uniformly while still supporting specialized behavior and data for each credential type.

The CredentialService class manages collections of credentials using Java Collections (e.g., ArrayList). It is responsible for adding, removing, and displaying credentials, and it collaborates with credential objects through composition. This class also demonstrates polymorphism by operating on Credential references rather than concrete subclasses.

User-related operations are handled by the UserService class, which manages user creation, authentication, and role-based access control. This class depends on the User hierarchy and demonstrates association between services and domain objects.

Utility functionality is separated into static service classes such as EncryptionService and PasswordGenerator. These classes provide reusable functionality and demonstrate the use of static methods, ensuring that utility behavior is shared across the system without requiring object instantiation.

The ConsoleUI class is responsible for handling all user interactions. It displays menus, reads user input, and delegates operations to the appropriate service classes. This separation improves maintainability and keeps business logic independent from user interface logic.

Finally, the Main class serves as the entry point of the application. It initializes the system and starts the console-based user interface.

Overall, the system demonstrates key OOP principles including encapsulation, inheritance, polymorphism, abstraction, and composition. The collaboration between classes results in a modular, maintainable, and extensible password management system.