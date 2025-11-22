package com.stemlink.tutor;

public class Exercise1 {
    public static void main(String[] args){
        Student stu01 = new Student("Alice Johnson" , "alice@email.com");
        Student stu02 = new Student("Bob Smith" , "bob@email.com");
        Student stu03 = new Student("Carol White" , "carol@email.com");

        stu01.getDetails();
        stu02.getDetails();
        stu03.getDetails();
        System.out.println("Total students registered : " + Student.getTotalStudents());

    }

}

class Student {
    private final String studentId;
    private String name;
    private String email;

    public static int  totalStudents = 0 ;
    public static int studentCounter = 1;

    public Student(String name, String email){
        this.email = email;
        this.name = name;
        this.studentId = String.format("STU-%03d" , studentCounter);
        totalStudents++;
        studentCounter++;

    }

    public String getDetails(){
        String detail = "Studnet created : " + this.studentId + " , " + this.name + " , "+ this.email;
        System.out.println(detail);
        return detail;
    }
    public static int getTotalStudents(){
        return totalStudents;
    }

}

