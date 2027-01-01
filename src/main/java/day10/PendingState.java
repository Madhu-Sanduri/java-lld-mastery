package day10;

class PendingState implements BookingState {
    @Override
    public void pay(Booking booking) {
        System.out.println("Payment successful");
        booking.setState(new ConfirmedState());
    }

    @Override
    public void cancel(Booking booking) {
        System.out.println("Booking cancelled");
        booking.setState(new CancelledState());
    }
}
