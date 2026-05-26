package com.project.ticket_booking_system.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Screen {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int screenId;

    @ManyToOne
    @JoinColumn(name = "theatre_id")
    private Theatre theatre;


//    public Screen(int screenId, List<Seat> seats) {
//        this.screenId = screenId;
//        this.seats = seats;
//    }
//
//    public void  addSeats(final Seat seat){
//        seats.add(seat);
//    }
//
//    public int getScreenId() {
//        return screenId;
//    }
//
//    public List<Seat> getSeats() {
//        return seats;
//    }
}
