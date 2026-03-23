package com.movie.service;

import com.movie.entity.*;
import jakarta.persistence.*;
import java.util.List;

public class MovieBookingService {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("moviePU");

    public Movie getMovieById(Long id) {
    EntityManager em = emf.createEntityManager();
    Movie movie = em.find(Movie.class, id);
    em.close();
    return movie;
    }

    public Theater getTheaterById(Long id) {
    EntityManager em = emf.createEntityManager();
    Theater theater = em.find(Theater.class, id);
    em.close();
    return theater;
    }

    public void addMovie(Movie movie) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(movie);
        em.getTransaction().commit();
        em.close();
    }

    public void addTheater(Theater theater) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(theater);
        em.getTransaction().commit();
        em.close();
    }

    public void bookTicket(Ticket ticket) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(ticket);
        em.getTransaction().commit();
        em.close();
    }

    public List<Ticket> getTicketsByMovie(Long movieId) {
        EntityManager em = emf.createEntityManager();
        List<Ticket> tickets = em.createQuery(
            "SELECT t FROM Ticket t WHERE t.movie.id = :mid", Ticket.class)
            .setParameter("mid", movieId)
            .getResultList();
        em.close();
        return tickets;
    }

    public int getAvailableSeats(Long theaterId) {
        EntityManager em = emf.createEntityManager();
        Theater theater = em.find(Theater.class, theaterId);
        int booked = theater.getTickets().size();
        em.close();
        return theater.getTotalSeats() - booked;
    }
}