package hei.school.hotelbooking;



import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {

    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return bookings;
    }

    public List<Booking> addBooking(Booking booking) {


        if (booking.getRoomNumber() < 1 || booking.getRoomNumber() > 9) {
            throw new RuntimeException("Les chambres sont entre 1 et 9");
        }


        for (Booking b : bookings) {

            if (b.getRoomNumber() == booking.getRoomNumber()
                    && b.getBookingDate().equals(booking.getBookingDate())) {

                throw new RuntimeException("Chambre déjà réservée pour cette date");
            }
        }

        bookings.add(booking);
        return bookings;
    }
}
