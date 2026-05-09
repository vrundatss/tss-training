package com.tss.assign.model;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Student {


    private int id;
    private String name;
    private Course registeredCourses[] = new Course[3];
    private double feesPaid;
    private double totalFees;
    private int courseCount = 0;


    private static final Set<Integer> usedIds = new HashSet<>();

    public Student(String name) {
        this.id = generateUniqueId();
        this.name = name;
    }

    private int generateUniqueId() {
        Random rand = new Random();
        int newId;
        do {
            newId = 100 + rand.nextInt(900);
        } while (usedIds.contains(newId));
        usedIds.add(newId);
        return newId;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws Exception{
        if (name.isEmpty()) {
            throw new Exception("Name cannot be empty!");
        }

        if (!name.matches("[a-zA-Z ]+")) {
            throw new Exception("Name must contain only alphabets!");
        }

        this.name = name;
    }

    public int getCourseCount() {
        return courseCount;
    }

    public Course[] getRegisteredCourses() {
        return registeredCourses;
    }

    public void incrementCourseCount()
    {
        courseCount++;
    }
    public void decrementCourseCount()
    {
        if (courseCount > 0)
            courseCount--;
    }
//
//    public Course[] getCourse() {
//        return courses;
//    }

//    public void setCourse(String course)throws Exception {
//        if ( course.isEmpty()) {
//            throw new Exception("Name cannot be empty!");
//        }
//
//        if (!course.matches("[a-zA-Z ]+")) {
//            throw new Exception("Name must contain only alphabets!");
//        }
//
//        this.course = course;
//    }


//    public void payFees(double amount) {
//        if (amount <= 0) {
//            System.out.println("Invalid amount.");
//            return;
//        }
//        if (amount > getPendingFees()) {
//            System.out.println("Amount exceeds pending fees.");
//            return;
//        }
//        feesPaid += amount;
////        System.out.println("Payment successful for course " + courseName + ". Remaining: " + getPendingFees());
//    }
//
//    public double getPendingFees() {
//        double pending = 0;
//        for (int i = 0; i < courseCount; i++) {
//            pending += registeredCourses[i].getPendingFees();
//        }
//        return pending;
//    }


//    public void registerCourse(Course course) {
//        if (courseCount >= 3) {
//            System.out.println("Maximum 3 courses can be registered per student.");
//            return;
//        }
//
//        for (int i = 0; i < courseCount; i++) {
//            if (registeredCourses[i].getCourseId() == course.getCourseId() ||
//                    registeredCourses[i].getCourseName().equalsIgnoreCase(course.getCourseName()))
//            {
//                System.out.println("Student already registered for course: " + course.getCourseName());
//                return;
//            }
//        }
//
//        registeredCourses[courseCount++] = course;
//        System.out.println("Course registered successfully: " + course.getCourseName());
//    }
//
//    public boolean UnenrollCourse(Course course) {
//
//        for (int i = 0; i < courseCount; i++) {
//            if (registeredCourses[i].getCourseId() == course.getCourseId()) {
//                for (int j = i; j < courseCount - 1; j++) {
//                    registeredCourses[j] = registeredCourses[j + 1];
//                }
//                registeredCourses[--courseCount] = null;
//                return true;
//            }
//        }
//        return false;
//    }
//
//
//    private double getTotalFees() {
//        double total = 0;
//        for (int i = 0; i < courseCount; i++) {
//            total += registeredCourses[i].getTotalFees();
//        }
//        return total;
//    }
//
//    private double getTotalFeesPaid() {
//        double paid = 0;
//        for (int i = 0; i < courseCount; i++) {
//            paid += (registeredCourses[i].getTotalFees() - registeredCourses[i].getPendingFees());
//        }
//        return paid;
//    }
//
//    private String getRegisteredCoursesNames() {
//        if (registeredCourses == null || courseCount == 0) {
//            return "No courses";
//        }
//        StringBuilder sb = new StringBuilder();
//        for (int i = 0; i < courseCount; i++) {
//            sb.append(registeredCourses[i].getCourseName());
//            if (i < courseCount - 1) sb.append(", ");
//        }
//        return sb.toString();
//    }
//
//    public void updateRegisteredCourse(Course updatedCourse) {
//        for (int i = 0; i < courseCount; i++) {
//            if (registeredCourses[i].getCourseId() == updatedCourse.getCourseId()) {
//                double paidBefore = registeredCourses[i].getTotalFees() - registeredCourses[i].getPendingFees();
//                registeredCourses[i] = updatedCourse;
//
//                double pending = updatedCourse.getTotalFees() - paidBefore;
//                if (pending < 0)
//                    pending = 0;
//            }
//        }
//    }
//
//    public void displayAllDetails(){
////        System.out.println("Student Details ==> ");
////        System.out.println("Id : " + id + "  |  " + "Name : " + name + "  |  " + "Course : "+ course + "  |  " +"Fees Paid : "+ feesPaid + "  |  " + "Total fees : " + totalFees);
//
//
//        System.out.printf("%-8d %-20s %-30s %-15.2f %-15.2f\n",
//                id,
//                name,
//                getRegisteredCoursesNames(),
//                getTotalFeesPaid(),
//                getTotalFees());
//
//        //        System.out.println("Id : " + id);
////        System.out.println("Name : " + name);
////        System.out.println("Course : "+ course);
////        System.out.println("Fees Paid : "+ feesPaid);
////        System.out.println("Total fees : " + totalFees);
//
//    }
}
