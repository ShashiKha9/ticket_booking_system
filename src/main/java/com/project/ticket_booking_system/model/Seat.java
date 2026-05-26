package com.project.ticket_booking_system.model;
import com.project.ticket_booking_system.commonEnum.SeatCategory;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long seatId;
    private  int seatRow;
    @Enumerated(EnumType.STRING)
    private  SeatCategory seatCategory;
    @ManyToOne
    @JoinColumn(name = "screen_id")
    private Screen screen;

//    public Seat(int seatId, int row, SeatCategory seatCategory) {
//        this.seatId = seatId;
//        this.row = row;
//        this.seatCategory = seatCategory;
//    }
//
//    public int getSeatId() {
//        return seatId;
//    }
//
//    public int getRow() {
//        return row;
//    }
//
//    public SeatCategory getSeatCategory() {
//        return seatCategory;
//    }
}
