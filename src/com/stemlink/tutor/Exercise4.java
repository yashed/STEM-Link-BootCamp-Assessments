package com.stemlink.tutor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exercise4 {
    public static void main(String[] args){
        System.out.println("=== Creating Different Session Requests ===\n");

        // 1. Simple session (only required fields)
        SessionRequest simple = new SessionRequest.Builder(
                "STU-001",
                "MEN-003",
                "Java Basics"
        ).build();

        System.out.println("1. Simple Session:");
        System.out.println(simple);
        System.out.println();

        // 2. Detailed session with notes and materials
        SessionRequest detailed = new SessionRequest.Builder(
                "STU-002",
                "MEN-005",
                "Spring Boot REST APIs"
        )
                .sessionNotes("Focus on exception handling and validation")
                .materialsNeeded(Arrays.asList("Laptop", "Spring Boot docs", "Postman"))
                .preferredTime(LocalDateTime.now().plusDays(3))
                .build();

        System.out.println("2. Detailed Session:");
        System.out.println(detailed);
        System.out.println();

        // 3. Urgent session
        SessionRequest urgent = new SessionRequest.Builder(
                "STU-003",
                "MEN-002",
                "Database Design"
        )
                .isUrgent(true)
                .preferredTime(LocalDateTime.now().plusDays(2))
                .sessionNotes("Need help before exam!")
                .build();

        System.out.println("3. Urgent Session:");
        System.out.println(urgent);
        System.out.println();

        // 4. Group session
        SessionRequest group = new SessionRequest.Builder(
                "STU-004",
                "MEN-001",
                "React Fundamentals"
        )
                .sessionType("GROUP")
                .maxStudents(4)
                .materialsNeeded(Arrays.asList("Laptop", "VS Code", "Node.js installed"))
                .build();

        System.out.println("4. Group Session:");
        System.out.println(group);
        System.out.println();

        // 5. Test validation - try invalid group size
        try {
            SessionRequest invalid = new SessionRequest.Builder(
                    "STU-005",
                    "MEN-002",
                    "Advanced Java"
            )
                    .sessionType("GROUP")
                    .maxStudents(1) // Should be at least 2 for group
                    .build();
        } catch (IllegalArgumentException e) {
            System.out.println("5. Validation Test:");
            System.out.println("✅ Caught error: " + e.getMessage());
        }
    }
}

class SessionRequest{

    //Required Fields
    final String studentId;
    final String mentorId;
    final String subject;

    //Optional Fields
    private String sessionNotes ="";
    private List<String> materialsNeeded = new ArrayList<>();
    private boolean isUrgent = false;
    private LocalDateTime preferredTime = null;
    private int maxStudents = 1;
    private String sessionType = "INDIVIDUAL";

    private SessionRequest(Builder builder){
        this.studentId = builder.studentId;
        this.mentorId = builder.mentorId;
        this.subject = builder.subject;

        this.sessionNotes = builder.sessionNotes;
        this.materialsNeeded = builder.materialsNeeded;
        this.isUrgent = builder.isUrgent;
        this.preferredTime = builder.preferredTime;
        this.maxStudents = builder.maxStudents;
        this.sessionType = builder.sessionType;

    }

    public String getStudentId() {
        return this.studentId;
    }

    public String getMentorId() {
        return this.mentorId;
    }

    public String getSubject() {
        return this.subject;
    }

    public String getSessionNotes() {
        return this.sessionNotes;
    }

    public List<String> getMaterialsNeeded() {
        return this.materialsNeeded;
    }

    public boolean isUrgent() {
        return this.isUrgent;
    }

    public LocalDateTime getPreferredTime() {
        return this.preferredTime;
    }

    public int getMaxStudents() {
        return this.maxStudents;
    }

    public String getSessionType(){
        return this.sessionType;
    }
    @Override
    public String toString(){
        String type = (maxStudents > 1)
                ? "GROUP (max " + maxStudents + " students)"
                : "INDIVIDUAL";

        return "SessionRequest {\n" +
                "  Student: " + studentId + " | Mentor: " + mentorId + "\n" +
                "  Subject: " + subject + "\n" +
                "  Type: " + type + " | Urgent: " + (isUrgent ? "Yes" : "No") + "\n" +
                "  Notes: " + (sessionNotes.isEmpty() ? "(none)" : sessionNotes) + "\n" +
                "  Materials: " + (materialsNeeded.isEmpty() ? "(none)" : materialsNeeded) + "\n" +
                "  Preferred Time: " +
                (preferredTime == null ? "Not specified" : preferredTime) + "\n" +
                "}";
    }
    static class Builder{
        final String studentId;
        final String mentorId;
        final String subject;

        private String sessionNotes = "";

        private List<String> materialsNeeded = new ArrayList<>();
        private boolean isUrgent = false;
        private LocalDateTime preferredTime = null;
        private int maxStudents = 1;
        private String sessionType = "INDIVIDUAL";

        public Builder(String studentId, String mentorId , String subject) {
            this.studentId = studentId;
            this.mentorId = mentorId;
            this.subject = subject;
        }

        public Builder materialsNeeded(List<String> materialsNeeded) {
            this.materialsNeeded = new ArrayList<>(materialsNeeded);
            return this;
        }

        public Builder isUrgent(boolean urgent) {
            isUrgent = urgent;
            return this;
        }

        public Builder preferredTime(LocalDateTime preferredTime) {
            this.preferredTime = preferredTime;
            return this;
        }

        public Builder maxStudents(int maxStudents) {
            this.maxStudents = maxStudents;
            return this;
        }
        public Builder sessionNotes(String notes){
            this.sessionNotes = notes;
            return this;
        }
        public  Builder sessionType(String sessionType){
            this.sessionType = sessionType.toUpperCase();
            return this;
        }

        public SessionRequest build(){
            //validate subject
            if(subject == null || subject.trim().isEmpty()){
                throw new IllegalArgumentException("Subject cannot be empty");
            }
            //validate group sessions
            if(sessionType.equals("GROUP") && maxStudents < 2){
                throw new IllegalArgumentException("Group sessions must allow at least 2 students");
            }
            //validate urgent sessions: must be withing 7 days
            if(isUrgent && preferredTime != null){
                LocalDateTime maxAllowed = LocalDateTime.now().plusDays(7);
                if(preferredTime.isAfter(maxAllowed)){
                    throw new IllegalArgumentException("Urgent Sessions cannot be scheduled more than 7 days in advance");
                }
            }
            return new SessionRequest(this);
        }

    }



}