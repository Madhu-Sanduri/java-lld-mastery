package day10;

class CancelledState implements BookingState {
    @Override
    public void pay(Booking booking) {
        System.out.println("Cannot pay for a cancelled booking");
    }

    @Override
    public void cancel(Booking booking) {
        System.out.println("Booking is already cancelled");
    }
}