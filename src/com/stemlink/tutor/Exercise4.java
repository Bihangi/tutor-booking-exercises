package com.stemlink.tutor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Arrays;

public class Exercise4 {
    public static void main(String[] args) {
        System.out.println("=== Creating Different Session Requests ===\n");

        SessionRequest simple = new SessionRequest.Builder(
                "STU-001", "MEN-003", "Java Basics"
        ).build();

        System.out.println("1. Simple Session:");
        System.out.println(simple);
        System.out.println();

        SessionRequest detailed = new SessionRequest.Builder(
                "STU-002", "MEN-005", "Spring Boot REST APIs"
        )
                .sessionNotes("Focus on exception handling and validation")
                .materialsNeeded(Arrays.asList("Laptop", "Spring Boot docs", "Postman"))
                .preferredTime(LocalDateTime.now().plusDays(3))
                .build();

        System.out.println("2. Detailed Session:");
        System.out.println(detailed);
        System.out.println();

        SessionRequest urgent = new SessionRequest.Builder(
                "STU-003", "MEN-002", "Database Design"
        )
                .isUrgent(true)
                .preferredTime(LocalDateTime.now().plusDays(2))
                .sessionNotes("Need help before exam!")
                .build();

        System.out.println("3. Urgent Session:");
        System.out.println(urgent);
        System.out.println();

        SessionRequest group = new SessionRequest.Builder(
                "STU-004", "MEN-001", "React Fundamentals"
        )
                .maxStudents(4)
                .materialsNeeded(Arrays.asList("Laptop", "VS Code", "Node.js installed"))
                .build();

        System.out.println("4. Group Session:");
        System.out.println(group);
        System.out.println();

        try {
            SessionRequest invalid = new SessionRequest.Builder(
                    "STU-005", "MEN-002", "Advanced Java"
            )
                    .maxStudents(1)
                    .build();
        } catch (IllegalArgumentException e) {
            System.out.println("5. Validation Test:");
            System.out.println("✅ Caught error: " + e.getMessage());
        }
    }
}

final class SessionRequest {
    private final String studentId;
    private final String mentorId;
    private final String subject;
    private final String sessionNotes;
    private final List<String> materialsNeeded;
    private final boolean isUrgent;
    private final LocalDateTime preferredTime;
    private final int maxStudents;

    private SessionRequest(Builder b) {
        this.studentId = b.studentId;
        this.mentorId = b.mentorId;
        this.subject = b.subject;
        this.sessionNotes = b.sessionNotes;
        this.materialsNeeded = new ArrayList<>(b.materialsNeeded);
        this.isUrgent = b.isUrgent;
        this.preferredTime = b.preferredTime;
        this.maxStudents = b.maxStudents;
    }

    public String getStudentId() { return studentId; }
    public String getMentorId() { return mentorId; }
    public String getSubject() { return subject; }
    public String getSessionNotes() { return sessionNotes; }
    public List<String> getMaterialsNeeded() { return new ArrayList<>(materialsNeeded); }
    public boolean isUrgent() { return isUrgent; }
    public LocalDateTime getPreferredTime() { return preferredTime; }
    public int getMaxStudents() { return maxStudents; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        StringBuilder sb = new StringBuilder();
        sb.append("SessionRequest {\n");
        sb.append("  Student: ").append(studentId).append(" | Mentor: ").append(mentorId).append("\n");
        sb.append("  Subject: ").append(subject).append("\n");
        if (maxStudents > 1) {
            sb.append("  Type: Group (max ").append(maxStudents).append(" students) | Urgent: ").append(isUrgent ? "Yes" : "No").append("\n");
        } else {
            sb.append("  Type: Individual | Urgent: ").append(isUrgent ? "Yes" : "No").append("\n");
        }
        sb.append("  Notes: ").append(sessionNotes.isEmpty() ? "(none)" : sessionNotes).append("\n");
        sb.append("  Materials: ").append(materialsNeeded.isEmpty() ? "(none)" : materialsNeeded).append("\n");
        sb.append("  Preferred Time: ").append(preferredTime == null ? "Not specified" : preferredTime.format(fmt)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    public static class Builder {
        private final String studentId;
        private final String mentorId;
        private final String subject;

        private String sessionNotes = "";
        private List<String> materialsNeeded = new ArrayList<>();
        private boolean isUrgent = false;
        private LocalDateTime preferredTime = null;
        private int maxStudents = 1;

        public Builder(String studentId, String mentorId, String subject) {
            this.studentId = Objects.requireNonNull(studentId, "studentId required");
            this.mentorId = Objects.requireNonNull(mentorId, "mentorId required");
            this.subject = Objects.requireNonNull(subject, "subject required");
        }

        public Builder sessionNotes(String notes) {
            this.sessionNotes = notes == null ? "" : notes;
            return this;
        }

        public Builder materialsNeeded(List<String> materials) {
            this.materialsNeeded = materials == null ? new ArrayList<>() : new ArrayList<>(materials);
            return this;
        }

        public Builder isUrgent(boolean urgent) {
            this.isUrgent = urgent;
            return this;
        }

        public Builder preferredTime(LocalDateTime time) {
            this.preferredTime = time;
            return this;
        }

        public Builder maxStudents(int max) {
            this.maxStudents = max;
            return this;
        }

        public SessionRequest build() {
            // validations
            if (subject.trim().isEmpty()) {
                throw new IllegalArgumentException("Subject must not be empty");
            }
            if (maxStudents > 1 && maxStudents < 2) {
                throw new IllegalArgumentException("Group sessions must allow at least 2 students");
            }
            if (isUrgent && preferredTime != null) {
                if (preferredTime.isAfter(LocalDateTime.now().plusDays(7))) {
                    throw new IllegalArgumentException("Urgent sessions cannot be scheduled more than 7 days in advance");
                }
            }
            return new SessionRequest(this);
        }
    }
}
