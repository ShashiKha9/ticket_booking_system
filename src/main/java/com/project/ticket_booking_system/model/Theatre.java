package com.project.ticket_booking_system.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Theatre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int theatreId;
    private  String name;
    @OneToMany(mappedBy = "theatre")
    private  List<Screen> screens;
    @Embedded
    private  Address address;

//    public Theatre(int theatreId, String name, List<Screen> screens, Address address) {
//        this.theatreId = theatreId;
//        this.name = name;
//        this.screens = screens;
//        this.address = address;
//    }
//
//    public void addScreen(final Screen screen){
//        screens.add(screen);
//
//    }
//
//    public int getTheatreId() {
//        return theatreId;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public List<Screen> getScreens() {
//        return screens;
//    }
//
//    public Address getAddress() {
//        return address;
//    }
}
