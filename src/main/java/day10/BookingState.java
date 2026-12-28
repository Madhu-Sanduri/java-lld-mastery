package day10;

public interface BookingState {

    void pay(Booking booking);
    void cancel(Booking booking);
}
