# Contacts CRUD with Java

A simple console-based phone book application built in Java that allows users to manage contacts, including persons and organizations. The application supports basic CRUD operations (Create, Read, Update, Delete) and search functionality.

## Features

- **Add Contacts**: Add new person or organization contacts with relevant details.
- **List Contacts**: Display all stored contacts with indexed list.
- **Search Contacts**: Search through contacts by name, address, or other fields.
- **Edit Contacts**: Modify existing contact information.
- **Delete Contacts**: Remove contacts from the phone book.
- **Persistence**: Save and load contacts from a file using Java serialization (optional).
- **Phone Number Validation**: Validates phone numbers with support for international formats, parentheses, and separators.

## Requirements

- Java 25 or higher
- Maven 3.6 or higher

## Installation

1. Clone the repository:
   ```
   git clone https://github.com/yourusername/contacts-crud-with-java.git
   cd contacts-crud-with-java
   ```

2. Build the project using Maven:
   ```
   mvn clean compile
   ```

## Usage

Run the application with Maven:

```
mvn exec:java -Dexec.mainClass="br.com.joaodev.contacts.Main"
```

To persist data, provide a filename as an argument:

```
mvn exec:java -Dexec.mainClass="br.com.joaodev.contacts.Main" -Dexec.args="contacts.db"
```

### Menu Options

- **add**: Add a new contact (person or organization)
- **list**: List all contacts and select one to view/edit/delete
- **search**: Search for contacts by query
- **count**: Display the total number of contacts
- **exit**: Exit the application

### Contact Types

- **Person**: Includes name, surname, birth date, gender, and phone number
- **Organization**: Includes organization name, address, and phone number

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── br/com/joaodev/contacts/
│   │       ├── Main.java          # Main application class with console menu
│   │       ├── PhoneBook.java     # Manages the collection of contacts and persistence
│   │       ├── Record.java        # Abstract base class for contacts
│   │       ├── Person.java        # Person contact implementation
│   │       └── Organization.java  # Organization contact implementation
│   └── resources/
└── test/
    └── java/
```

## Contributing

Feel free to fork the repository and submit pull requests for improvements or bug fixes.

