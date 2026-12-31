package com.aryan.kafka.event;
// Simple event message sent to Kafka when a student is created
public class StudentEvent {
    private Long studentId; private String studentName; private String department; private String action;
    public StudentEvent() { }
    public StudentEvent(Long studentId, String studentName, String department, String action) {
        this.studentId = studentId; this.studentName = studentName;
        this.department = department; this.action = action;
    }
    public Long getStudentId() { return studentId; } public void setStudentId(Long id) { this.studentId = id; }
    public String getStudentName() { return studentName; } public void setStudentName(String n) { this.studentName = n; }
    public String getDepartment() { return department; } public void setDepartment(String d) { this.department = d; }
    public String getAction() { return action; } public void setAction(String a) { this.action = a; }
}
