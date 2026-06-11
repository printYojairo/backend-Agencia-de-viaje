package viajes_backend.controller;

import org.springframework.web.bind.annotation.*;
import viajes_backend.dto.BookingResponse;
import viajes_backend.dto.TravelResponse;
import viajes_backend.entity.Booking;
import viajes_backend.entity.User;
import viajes_backend.service.BookingService;
import viajes_backend.service.TravelService;
import viajes_backend.service.AuthService;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin("*")
public class BookingController {

    private final BookingService service;
    private final TravelService travelService;
    private final AuthService authService;

    public BookingController(
            BookingService service,
            TravelService travelService,
            AuthService authService
    ) {
        this.service = service;
        this.travelService = travelService;
        this.authService = authService;
    }

    @PostMapping
    public Booking createBooking(
            @RequestParam String userId,
            @RequestParam String travelId,
            @RequestParam int travelers,
            @RequestParam String travelDate
    ) {
        return service.createBooking(userId, travelId, travelers, travelDate);
    }

    @GetMapping("/{userId}")
    public List<BookingResponse> getUserBookings(@PathVariable String userId) {

        List<Booking> bookings = service.getBookingsByUser(userId);
        User user = authService.getUserById(userId);

        return bookings.stream()
                .map(b -> {
                    TravelResponse t = travelService.getTravelById(b.getTravelId());

                    return new BookingResponse(
                            b.getId(),
                            b.getTravelId(),
                            t.getTitle(),
                            t.getDestination(),
                            t.getPrice(),
                            b.getTravelers(),
                            b.getTravelDate(),
                            b.getStatus(),
                            t.getImageUrl(),
                            user.getName()
                    );
                })
                .toList();
    }

    @PutMapping("/cancel")
    public Booking cancelBooking(
            @RequestParam String userId,
            @RequestParam String bookingId
    ) {
        service.cancelBooking(userId, bookingId);

        return service.getBookingsByUser(userId)
                .stream()
                .filter(b -> b.getId().equals(bookingId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
    }

    @GetMapping("/admin/all")
    public List<BookingResponse> getAllBookings() {
        List<Booking> bookings = service.getAllBookings();

        return bookings.stream()
                .map(b -> {
                    TravelResponse t = travelService.getTravelById(b.getTravelId());

                    User user = authService.getUserById(b.getUserId());

                    return new BookingResponse(
                            b.getId(),
                            b.getTravelId(),
                            t.getTitle(),
                            t.getDestination(),
                            t.getPrice(),
                            b.getTravelers(),
                            b.getTravelDate(),
                            b.getStatus(),
                            t.getImageUrl(),
                            user.getName() //
                    );
                })
                .toList();
    }

    @PutMapping("/admin/status")
    public Booking updateStatus(
            @RequestParam String bookingId,
            @RequestParam String status
    ) {
        return service.updateBookingStatus(bookingId, status);
    }
}
