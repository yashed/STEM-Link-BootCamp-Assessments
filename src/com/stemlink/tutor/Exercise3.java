package com.stemlink.tutor;

import java.time.LocalDateTime;
import java.util.Objects;

public class Exercise3 {
    public static void main(String[] args){
            // Create a booking
            Booking booking1 = new Booking(
                    "STU-001",
                    "MEN-005",
                    "Core Java OOP",
                    LocalDateTime.of(2025, 11, 20, 14, 0),
                    2
            );

            System.out.println("Original Booking:");
            System.out.println(booking1.getBookingDetails());

            // Try to "modify" - must create new object
            Booking booking2 = new Booking(
                    booking1.getStudentId(),
                    booking1.getMentorId(),
                    booking1.getSubject(),
                    LocalDateTime.of(2025, 11, 21, 14, 0), // Changed date
                    3 // Changed duration
            );

            System.out.println("\n'Modified' Booking (new object):");
            System.out.println(booking2.getBookingDetails());

            // Demonstrate immutability
            System.out.println("\nAre they the same object? " + (booking1 == booking2));
            System.out.println("Original booking unchanged? " +
                    (booking1.getDurationHours() == 2));
        }
}
class Booking{
    final String bookingId;
    final String studentId;
    final String mentorId;
    final String subject ;
    final LocalDateTime scheduledTime;
    final int durationHours;
    final LocalDateTime createdAt ;
    final String status  ;
    static int bookingCounter = 1;

    public Booking(String studentId , String mentorId, String subject , LocalDateTime scheduledTime , int durantionHours){
        this.studentId = studentId;
        this.mentorId = mentorId;
        this.subject =subject;
        this.scheduledTime = scheduledTime;
        this.durationHours = durantionHours;
        this.status = "PENDING";
        this.createdAt = LocalDateTime.now();

        this.bookingId = String.format("BK-%03d" , bookingCounter);
        bookingCounter++;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getMentorId() {
        return mentorId;
    }

    public String getSubject() {
        return subject;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    public int getDurationHours() {
        return durationHours;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getStatus() {
        return status;
    }

    public static int getBookingCounter() {
        return bookingCounter;
    }

    public String getBookingDetails(){
        return "Booking ID: " + this.bookingId + "\n" +
                "Student: " + this.studentId + " | " + "Mentor: " + this.mentorId + "\n" +
                "Subject: " + this.subject + "\n" +
                "Scheduled: " + this.scheduledTime + "\n" +
                "Duration: " + this.durationHours + " hours " + "\n" +
                "Status: " + this.status + "\n" +
                "Created: " + this.createdAt;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Booking)) return false;
        Booking other = (Booking) obj;
        return this.bookingId.equals(other.bookingId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.bookingId);
    }

}

class BookingModificationTest{
    Booking booking2 = new Booking(
            "STU-001",
            "MEN-005",
            "Core Java OOP",
            LocalDateTime.of(2025, 11, 20, 14, 0),
            2
    );

}