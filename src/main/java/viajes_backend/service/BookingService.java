package viajes_backend.service;

import org.springframework.stereotype.Service;
import viajes_backend.entity.Booking;
import viajes_backend.respository.BookingRepository;

import java.util.List;
import java.util.UUID;

@Service
public class BookingService {

    private final BookingRepository repository;

    public BookingService(BookingRepository repository) {
        this.repository = repository;
    }

    public Booking createBooking(String userId, String travelId, int travelers, String travelDate) {
        Booking booking = Booking.builder()
                .id(UUID.randomUUID().toString())
                .userId(userId)
                .travelId(travelId)
                .travelers(travelers)
                .travelDate(travelDate)
                .status("PENDIENTE")
                .build();

        return repository.save(booking);
    }

    public List<Booking> getBookingsByUser(String userId) {
        return repository.findByUserId(userId);
    }

    public void cancelBooking(String userId, String bookingId) {
        Booking booking = repository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

        if (!booking.getUserId().equals(userId)) {
            throw new RuntimeException("No puedes cancelar esta reserva");
        }

        booking.setStatus("CANCELADA");
        repository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return repository.findAll();
    }

    public Booking updateBookingStatus(String bookingId, String status) {
        Booking booking = repository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

        booking.setStatus(status);
        return repository.save(booking);
    }
}
