package lib.restaurant.restauranttables;

public class RestaurantTable {
    private final String name;
    private TableStatus status;
    private String reservationName;
    private String guests;
    private String time;
    private String comment;
    private String phoneNumber;
    private String email;

    public RestaurantTable(String name) {
        this.name = name;
        this.status = TableStatus.FREE;
    }

    public TableStatus getStatus() {
        return status;
    }

    public String getReservationName() {
        return reservationName;
    }

    public String getName() {
        return name;
    }

    public String getGuests() {
        return guests;
    }

    public String getTime() {
        return time;
    }

    public String getComment() {
        return comment;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setGuests(String guests) {
        this.guests = guests;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setReservationName(String reservationName) {
        this.reservationName = reservationName;
    }

   public void toggleStatus() {
        if(status == TableStatus.FREE) {
            status = TableStatus.RESERVED;
        } else {
            status = TableStatus.FREE;
        }
   }

}
