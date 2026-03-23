# 🎬 Movie Booking System

**Movie Booking System** is a console-based Java application that allows users to manage movies, theaters, and book tickets interactively. The project is built using **Java**, **Maven**, and **JPA/Hibernate** for database operations.  

---

## **Features**

- **Add Movies** – Add movies with name and genre.
- **Add Theaters** – Add theaters with total seats and link them to movies.
- **Book Tickets** – Users can select a movie, theater, and seat number to book tickets.
- **View Tickets by Movie** – Fetch all tickets booked for a specific movie.
- **Check Available Seats** – Display the number of remaining seats in a theater.
- **Interactive Console Menu** – Provides a menu-driven interface for easy usage.

---

## **Entities & Relationships**

- **Movie**
  - `id`, `name`, `genre`
  - Linked to multiple theaters (**Many-to-Many**)
- **Theater**
  - `id`, `name`, `totalSeats`
  - Linked to multiple movies (**Many-to-Many**)
  - Linked to multiple tickets (**One-to-Many**)
- **Ticket**
  - `id`, `seatNumber`
  - Linked to one movie (**Many-to-One**)
  - Linked to one theater (**Many-to-One**)

---

## **Project Structure**

<img width="474" height="237" alt="image" src="https://github.com/user-attachments/assets/49f69687-573f-48dd-ade1-3d1b499446ef" />

## **Setup & Run**

1. **Clone the repository**

```bash
git clone https://github.com/ANDREA-NARCIS/Movie-Booking-System.git
cd Movie-Booking-System
Build with Maven
mvn clean install

**Run the application**
mvn exec:java -Dexec.mainClass="com.movie.App"

**Follow the interactive console menu to:**
Add movies and theaters
Book tickets
View tickets and available seats

**Technologies Used**
Java 17
Maven
JPA / Hibernate
MySQL (or any compatible RDBMS)
Console-based User Interface

**Database**
Database Name: movie_db
Tables:
Movie
Theater
Ticket
movie_theater (join table)
Hibernate automatically handles table creation and relationships.

**Example Output**
🎬 Welcome to the Movie Booking System 🎬

**--- Main Menu ---**
1. Add Movie
2. Add Theater
3. Book Ticket
4. View Tickets by Movie
5. Check Available Seats
6. Exit
Choose an option: 1

Enter Movie Name: Inception
Enter Genre: Sci-Fi
✅ Movie added successfully!
