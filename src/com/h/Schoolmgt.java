package com.h;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Student {
    private int id;
    private String name;
    private int grade;
    private int feesPaid;
    private int feesTotal;

    public Student(int id, String name, int grade) {
        this.feesPaid = 0;
        this.feesTotal = 30000;
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public void payFees(int fees) {
        feesPaid += fees;
        School.updateTotalMoneyEarned(fees);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getGrade() { return grade; }
    public int getFeesPaid() { return feesPaid; }
    public int getFeesTotal() { return feesTotal; }
    public int getRemainingFees() { return feesTotal - feesPaid; }

    @Override
    public String toString() {
        return "Student's name: " + name + " Total fees paid so far: $" + feesPaid;
    }
}

class Teacher {
    private int id;
    private String name;
    private int salary;
    private int salaryEarned;

    public Teacher(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.salaryEarned = 0;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getSalary() { return salary; }
    public void setSalary(int salary) { this.salary = salary; }

    public void receiveSalary(int salary) {
        salaryEarned += salary;
        School.updateTotalMoneySpent(salary);
    }

    @Override
    public String toString() {
        return "Name of the Teacher: " + name + " Total salary earned so far: $" + salaryEarned;
    }
}

class School {
    private List<Teacher> teachers;
    private List<Student> students;
    private static int totalMoneyEarned;
    private static int totalMoneySpent;

    public School(List<Teacher> teachers, List<Student> students) {
        this.teachers = teachers;
        this.students = students;
        totalMoneyEarned = 0;
        totalMoneySpent = 0;
    }

    public List<Teacher> getTeachers() { return teachers; }
    public void addTeacher(Teacher teacher) { teachers.add(teacher); }
    public List<Student> getStudents() { return students; }
    public void addStudent(Student student) { students.add(student); }
    public int getTotalMoneyEarned() { return totalMoneyEarned; }
    public int getTotalMoneySpent() { return totalMoneySpent; }

    public static void updateTotalMoneyEarned(int moneyEarned) {
        totalMoneyEarned += moneyEarned;
    }

    public static void updateTotalMoneySpent(int moneySpent) {
        totalMoneyEarned -= moneySpent;
    }

}

public class Schoolmgt {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Teacher> teacherList = new ArrayList<>();
        List<Student> studentList = new ArrayList<>();
        School ghs = new School(teacherList, studentList);

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add a Student");
            System.out.println("2. Add a Teacher");
            System.out.println("3. Pay Student Fees");
            System.out.println("4. Pay Teacher Salary");
            System.out.println("5. Display School Earnings");
            System.out.println("6. Get Student Fee Balance");
            System.out.println("7. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter Student details (ID, Name, Grade):");
                    int studentId = scanner.nextInt();
                    scanner.nextLine();
                    String studentName = scanner.nextLine();
                    int grade = scanner.nextInt();
                    scanner.nextLine();
                    studentList.add(new Student(studentId, studentName, grade));
                    System.out.println("Student added successfully!");
                    break;
                case 2:
                    System.out.println("Enter Teacher details (ID, Name, Salary):");
                    int teacherId = scanner.nextInt();
                    scanner.nextLine();
                    String teacherName = scanner.nextLine();
                    int salary = scanner.nextInt();
                    scanner.nextLine();
                    teacherList.add(new Teacher(teacherId, teacherName, salary));
                    System.out.println("Teacher added successfully!");
                    break;
                case 3:
                    System.out.println("Enter Student ID to pay fees:");
                    int payStudentId = scanner.nextInt();
                    System.out.println("Enter amount:");
                    int amount = scanner.nextInt();
                    scanner.nextLine();
                    boolean studentFound = false;
                    for (Student student : studentList) {
                        if (student.getId() == payStudentId) {
                            if (amount <= student.getRemainingFees()) {
                                student.payFees(amount);
                                System.out.println("Payment successful for " + student.getName());
                            } else {
                                System.out.println("Error: Amount exceeds remaining balance for " + student.getName());
                            }
                            studentFound = true;
                            break;
                        }
                    }
                    if (!studentFound) {
                        System.out.println("Error: Student ID not found!");
                    }
                    break;
                case 4:
                    System.out.println("Enter Teacher ID to pay salary:");
                    int payTeacherId = scanner.nextInt();
                    System.out.println("Enter amount:");
                    int salaryAmount = scanner.nextInt();
                    scanner.nextLine();
                    boolean teacherFound = false;
                    for (Teacher teacher : teacherList) {
                        if (teacher.getId() == payTeacherId) {
                            if (salaryAmount <= teacher.getSalary()) {
                                teacher.receiveSalary(salaryAmount);
                                System.out.println("Salary payment successful for " + teacher.getName());
                            } else {
                                System.out.println("Error: Salary amount exceeds the teacher's set salary of $" + teacher.getSalary());
                            }
                            teacherFound = true;
                            break;
                        }
                    }
                    if (!teacherFound) {
                        System.out.println("Error: Teacher ID not found!");
                    }
                    break;
                case 5:
                    System.out.println("Total money earned by the school: $" + ghs.getTotalMoneyEarned());
                    System.out.println("Total money spent by the school: $" + ghs.getTotalMoneySpent());
                    break;
                case 6:
                    System.out.println("Enter Student ID to check balance:");
                    int balanceStudentId = scanner.nextInt();
                    boolean found = false;
                    for (Student student : studentList) {
                        if (student.getId() == balanceStudentId) {
                            System.out.println("Remaining fee balance for " + student.getName() + " is: $" + student.getRemainingFees());
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Error: Student ID not found!");
                    }
                    break;
                case 7:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Try again after sometime....");
            }
        }
    }
}
