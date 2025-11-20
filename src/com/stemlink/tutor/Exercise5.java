package com.stemlink.tutor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Exercise5 {
    public static void main(String[] args) {
        BookingSystem.main(args);
    }
}

/* Models & Utils  */

/* Student (from Exercise1, adapted to use IdGenerator) */
class StudentModel {
    private final String studentId;
    private final String name;
    private final String email;

    public StudentModel(String name, String email) {
        this.studentId = IdGenerator.generateStudentId();
        this.name = name;
        this.email = email;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return String.format("%s - %s", studentId, name);
    }
}

/* Mentor */
class Mentor {
    private final String mentorId;
    private final String name;
    private final String specialization;
    private final double hourlyRate;
    private final double rating;

    public Mentor(String name, String specialization, double hourlyRate, double rating) {
        this.mentorId = IdGenerator.generateMentorId();
        this.name = name;
        this.specialization = specialization;
        this.hourlyRate = hourlyRate;
        this.rating = rating;
    }

    public String getMentorId() { return mentorId; }
    public String getName() { return name; }
    public double getHourlyRate() { return hourlyRate; }

    @Override
    public String toString() {
        return String.format("%s - %s (%s, LKR %.0f/hr, ⭐%.1f)", mentorId, name, specialization, hourlyRate, rating);
    }
}

/* Subject - immutable */
final class Subject {
    private final String subjectCode;
    private final String title;
    private final int creditHours;
    private final String category;

    public Subject(String subjectCode, String title, int creditHours, String category) {
        this.subjectCode = Objects.requireNonNull(subjectCode);
        this.title = Objects.requireNonNull(title);
        this.creditHours = creditHours;
        this.category = Objects.requireNonNull(category);
    }

    public String getSubjectCode() { return subjectCode; }
    public String getTitle() { return title; }
    public int getCreditHours() { return creditHours; }
    public String getCategory() { return category; }

    @Override
    public String toString() {
        return String.format("%s - %s (%d hrs)", subjectCode, title, creditHours);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Subject)) return false;
        Subject s = (Subject) o;
        return subjectCode.equals(s.subjectCode);
    }

    @Override
    public int hashCode() {
        return subjectCode.hashCode();
    }
}

/* IdGenerator utility */
class IdGenerator {
    private static int studentCounter = 1;
    private static int mentorCounter = 1;
    private static int bookingCounter = 1;

    private IdGenerator() {}

    public static String generateStudentId() {
        return String.format("STU-%03d", studentCounter++);
    }

    public static String generateMentorId() {
        return String.format("MEN-%03d", mentorCounter++);
    }

    public static String generateBookingId() {
        return String.format("BK-%03d", bookingCounter++);
    }
}

/* PlatformConstants */
class PlatformConstants {
    public static final int MIN_BOOKING_HOURS = 1;
    public static final int MAX_BOOKING_HOURS = 4;
    public static final int MAX_ADVANCE_BOOKING_DAYS = 30;

    public static final double STANDARD_HOURLY_RATE = 1500.0;
    public static final double URGENT_MULTIPLIER = 1.5;
    public static final double GROUP_DISCOUNT = 0.8;
    public static final double PLATFORM_FEE_PERCENTAGE = 0.15;

    private PlatformConstants() { throw new AssertionError("Cannot instantiate constants"); }
}

/* Booking model */
final class BookingModel {
    private final String bookingId;
    private final String studentId;
    private final String mentorId;
    private final String subject;
    private final LocalDateTime scheduledTime;
    private final int durationHours;
    private final LocalDateTime createdAt;
    private final String status;

    public BookingModel(String studentId, String mentorId, String subject, LocalDateTime scheduledTime, int durationHours) {
        this.bookingId = IdGenerator.generateBookingId();
        this.studentId = studentId;
        this.mentorId = mentorId;
        this.subject = subject;
        this.scheduledTime = scheduledTime;
        this.durationHours = durationHours;
        this.createdAt = LocalDateTime.now();
        this.status = "PENDING";
    }

    public String getBookingId() { return bookingId; }
    public String getStudentId() { return studentId; }
    public String getMentorId() { return mentorId; }
    public String getSubject() { return subject; }
    public LocalDateTime getScheduledTime() { return scheduledTime; }
    public int getDurationHours() { return durationHours; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public String getStatus() { return status; }
}

/* BookingSystem */

class BookingSystem {
    private static final List<StudentModel> students = new ArrayList<>();
    private static final List<Mentor> mentors = new ArrayList<>();
    private static final List<Subject> subjects = new ArrayList<>();
    private static final List<BookingModel> bookings = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   STEM Link Tutor Booking System       ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        initializeSubjects();
        registerUsers();
        createBookings();
        displayStatistics();
    }

    private static void initializeSubjects() {
        System.out.println("📚 Initializing subjects...");
        addSubject(new Subject("JAVA-01", "Core Java OOP", 40, "PROGRAMMING"));
        addSubject(new Subject("SPR-01", "Spring Boot Basics", 32, "PROGRAMMING"));
        addSubject(new Subject("DB-01", "Database Design", 24, "DATABASE"));
        addSubject(new Subject("REACT-01", "React Fundamentals", 36, "WEB"));
        addSubject(new Subject("DSA-01", "Data Structures", 48, "PROGRAMMING"));
    }

    private static void addSubject(Subject s) {
        subjects.add(s);
        System.out.println("  ✅ Added: " + s);
    }

    private static void registerUsers() {
        System.out.println("\n👥 Registering users...");
        StudentModel s1 = new StudentModel("Alice Johnson", "alice@email.com");
        StudentModel s2 = new StudentModel("Bob Smith", "bob@email.com");
        StudentModel s3 = new StudentModel("Carol White", "carol@email.com");
        students.addAll(Arrays.asList(s1, s2, s3));
        System.out.println("  👨‍🎓 Student registered: " + s1);
        System.out.println("  👨‍🎓 Student registered: " + s2);
        System.out.println("  👨‍🎓 Student registered: " + s3);

        Mentor m1 = new Mentor("Dr. Sarah Ahmed", "Java", 2000.0, 4.8);
        Mentor m2 = new Mentor("Prof. John Doe", "Spring Boot", 2500.0, 4.9);
        Mentor m3 = new Mentor("Ms. Emily Chen", "React", 1800.0, 4.7);
        mentors.addAll(Arrays.asList(m1, m2, m3));
        System.out.println();
        System.out.println("  👨‍🏫 Mentor registered: " + m1);
        System.out.println("  👨‍🏫 Mentor registered: " + m2);
        System.out.println("  👨‍🏫 Mentor registered: " + m3);
    }

    private static void createBookings() {
        System.out.println("\n📅 Creating bookings...");

        attemptBooking(
                students.get(0).getStudentId(),
                mentors.get(0).getMentorId(),
                "Core Java OOP",
                LocalDateTime.of(2025, 11, 20, 14, 0),
                2
        );

        attemptBooking(
                students.get(1).getStudentId(),
                mentors.get(1).getMentorId(),
                "Spring Boot Basics",
                LocalDateTime.of(2025, 11, 18, 10, 0),
                3
        );

        // Invalid duration booking (5 hours)
        attemptBooking(
                students.get(0).getStudentId(),
                mentors.get(2).getMentorId(),
                "React Fundamentals",
                LocalDateTime.of(2025, 11, 15, 16, 0),
                5
        );

        // Another valid booking
        attemptBooking(
                students.get(2).getStudentId(),
                mentors.get(2).getMentorId(),
                "React Fundamentals",
                LocalDateTime.of(2025, 11, 22, 9, 0),
                2
        );
    }

    private static void displayStatistics() {
        System.out.println("\n📊 System Statistics");
        System.out.println("═══════════════════════════════════════");
        System.out.println("  Total Students: " + students.size());
        System.out.println("  Total Mentors: " + mentors.size());
        System.out.println("  Total Subjects: " + subjects.size());
        System.out.println("  Total Bookings: " + bookings.size());

        double totalRevenue = 0.0;
        int totalDuration = 0;
        for (BookingModel b : bookings) {
            double base = FeeCalculator.calculateBaseFee("STANDARD", b.getDurationHours());
            double platform = FeeCalculator.calculatePlatformFee(base);
            totalRevenue += (base + platform);
            totalDuration += b.getDurationHours();
        }
        System.out.println("  Total Revenue: LKR " + String.format("%.2f", totalRevenue));
        System.out.println("  Average Duration: " +
                (bookings.isEmpty() ? 0.0 : String.format("%.2f", ((double) totalDuration / bookings.size()))) + " hours");
    }

    private static void attemptBooking(
            String studentId,
            String mentorId,
            String subject,
            LocalDateTime scheduledTime,
            int duration
    ) {
        System.out.println("\n  Attempting booking:");
        System.out.println("    Student: " + studentId);
        System.out.println("    Mentor: " + mentorId);
        System.out.println("    Subject: " + subject);
        System.out.println("    Time: " + scheduledTime);
        System.out.println("    Duration: " + duration + " hours");

        if (!BookingValidator.isValidBookingTime(scheduledTime)) {
            System.out.println("    ❌ Invalid booking time (must be in future)");
            return;
        }

        if (!BookingValidator.isValidDuration(duration)) {
            System.out.println("    ❌ Invalid duration (must be 1-4 hours)");
            return;
        }

        BookingModel booking = new BookingModel(studentId, mentorId, subject, scheduledTime, duration);
        bookings.add(booking);

        double baseFee = FeeCalculator.calculateBaseFee("STANDARD", duration);
        double platformFee = FeeCalculator.calculatePlatformFee(baseFee);
        double total = baseFee + platformFee;

        System.out.println("    ✅ Booking created: " + booking.getBookingId());
        System.out.println("    💰 Fees - Base: LKR " + baseFee +
                " | Platform: LKR " + platformFee +
                " | Total: LKR " + total);
    }
}
