package com.example.hospitality;

public class Room {
    private int roomId;
    private String roomNumber;
    private String roomType;
    private int capacity;
    private double price;

    public Room() {
    }

    public int getRoomId() { return roomId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "Room{" +
               "roomId=" + roomId +
               ", roomNumber='" + roomNumber + '\'' +
               ", roomType='" + roomType + '\'' +
               ", capacity=" + capacity +
               ", price=" + price +
               '}';
    }
}
