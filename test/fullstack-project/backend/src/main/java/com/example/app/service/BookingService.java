package com.example.app.service;

import com.example.app.entity.Booking;
import com.example.app.repository.BookingRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Optional<Booking> getBookingById(UUID id) {
        return bookingRepository.findById(id);
    }

    public Booking createBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    public Optional<Booking> updateBooking(UUID id, Booking bookingDetails) {
        return bookingRepository.findById(id).map(booking -> {
            booking.setStudentName(bookingDetails.getStudentName());
            booking.setStudentId(bookingDetails.getStudentId());
            booking.setRoom(bookingDetails.getRoom());
            booking.setBookingDate(bookingDetails.getBookingDate());
            booking.setReleased(bookingDetails.isReleased());
            return bookingRepository.save(booking);
        });
    }

    public boolean deleteBooking(UUID id) {
        if (bookingRepository.existsById(id)) {
            bookingRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
