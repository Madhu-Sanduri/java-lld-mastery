package day10;

class ConfirmedState implements BookingState {
    @Override
    public void pay(Booking booking) {
        System.out.println("Already paid");
    }

    @Override
    public void cancel(Booking booking) {
        System.out.println("Cancellation requested");
    }
}