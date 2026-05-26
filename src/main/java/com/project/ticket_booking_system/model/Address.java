package com.project.ticket_booking_system.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class Address {

    private String city;

    private String state;

    private String street;

    private String zipCode;

    private String latitude;

    private String longitude;
}
