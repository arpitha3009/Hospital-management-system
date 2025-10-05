package com.example.hospitality;

//Reservation.java (Bean)
public class Reservation {
 private int reservationId;
 private String guestName;
 private String roomNumber;
 private String checkInDate;
 private String checkOutDate;

 // Public no-argument constructor
 public Reservation() {
 }

 // Getters and setters for all fields
 public int getReservationId() { return reservationId; }
 public void setReservationId(int reservationId) { this.reservationId = reservationId; }

 public String getGuestName() { return guestName; }
 public void setGuestName(String guestName) { this.guestName = guestName; }

 public String getRoomNumber() { return roomNumber; }
 public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

 public String getCheckInDate() { return checkInDate; }
 public void setCheckInDate(String checkInDate) { this.checkInDate = checkInDate; }

 public String getCheckOutDate() { return checkOutDate; }
 public void setCheckOutDate(String checkOutDate) { this.checkOutDate = checkOutDate; }

 @Override
 public String toString() {
     return "Reservation{" +
            "reservationId=" + reservationId +
            ", guestName='" + guestName + '\'' +
            ", roomNumber='" + roomNumber + '\'' +
            ", checkInDate='" + checkInDate + '\'' +
            ", checkOutDate='" + checkOutDate + '\'' +
            '}';
 }
}
