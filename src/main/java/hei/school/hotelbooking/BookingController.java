package hei.school.hotelbooking;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }


    @GetMapping
    public List<Booking> getBookings(){
        return bookingService.getBookings();
    }


    @PostMapping
    public List<Booking> createBooking(@RequestBody Booking booking){
        return bookingService.addBooking(booking);
    }
}
