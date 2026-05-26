package com.project.ticket_booking_system.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "shows")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Show {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long showId;
    @ManyToOne
    private  Movie movie;
    @ManyToOne
    private  Screen screen;
    private  LocalDateTime startTime;
    private  Integer durationInMinutes;
    @Version
    private int version;
}
