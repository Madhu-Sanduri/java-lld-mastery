package day10;

public class Booking {

    private Long bookingId;
    private String name;
    private Enum state;

    public Booking() {
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Enum getState() {
        return state;
    }

    public void setState(CancelledState state) {
        this.state = state;
    }
}
