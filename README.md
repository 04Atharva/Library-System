# Console-Based Library Management System

## This Project is implementation of the following topics
**1. Java Topics:** 

- OOP Concepts 
- POJO classes                    
- DAO pattern for Java files
- JDBC API
- Core Java
- Classes and Object
- JAR file
- Exception Handling (try-catch)

##
## Tech Stack:  
- IDE: VSC, Intellij, Eclipse
- Language: Java (JDK 17 +)
- Database: MySQL
- Architecture: DAO design pattern, POJO
- API/ Libraries: JDBC, MySQL Connector/j
   

## Project Architecture: 
### Project is divided into four main parts: 

   * Java Main file
   * Java Book file
   * Java BookDAO file
   * MySQL Database
    
### Main file: 
This class is UI of this app.  
This shows user four options add book, show all books, remove a book and update a book.  
The Main class does not contain any methods necessary to do operations on the database.   
It only calls methods of the remaining Java classes through there objects.

### Book file:  
This is a Java POJO (Plain Old Java Object) file.  
This class act as a data carrier between Main and BookDAO file.  
This class implements concepts of Polymorphism.  
This only contains two constructors names Book.
This class has getter and setter methods.

### BookDAO file:  
DAO (Data Access Object) is a pattern used in Java.  
This pattern makes it easy for us to update multiple files with a single file.  
Libraries included in this class are part of JDBC (Java Database Connectivity);  
JAR (Java Archive) file.
This class contains these libraries:  

```java  
import java.sql.Connection;  
import java.sql.DriverManager;  
import java.sql.SQLException;  
import java.sql.PreparedStatement;  
import java.sql.ResultSet;    
``` 
This class contains five methods:  

- getConnection method (for connecting to database)
- addBook method (to add a book)
- viewAllBook method (to view all books)
- deleteBook method (to deleting a book)
- updateBook method (to update a book in database)  
### MySQL Database:  
Used to store data entered by user.  
Used to permanently store data entered by the user.  
The database enforces strict constraints to maintain data integrity 
Databse has three fields:  

- bookid  
- bookname    
- bookprice      


## To run Locally:   

1. Clone the repository: git clone https://github.com/04Atharva/Library-System.git   
 
2. Create a MySQL database named **books** and run this query:  

```sql  
   
   CREATE TABLE shelf (  
       bookid INT PRIMARY KEY AUTO_INCREMENT,  
       bookname VARCHAR(150) NOT NULL,  
       bookprice INT NOT NULL  
   );  
```
  
  
  
  
  
  
  
  
  
  


                
