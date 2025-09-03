/**
 * @description: This class represents a Rectangle with length and width
 * @author: Thái Nguyễn Tuấn Vinh
 * @version: 21
 * @created: 3/09/2025 9h30
 */

package edu.iuh.it.cs;

public class Course {
	private String id;
    private String title;
    private int credit;
    private String department;

    public Course(String id, String title, int credit, String department) {
        if (id == null || id.length() < 3)
            throw new IllegalArgumentException("ID must have at least 3 characters");
        if (!id.matches("[a-zA-Z0-9]+"))
            throw new IllegalArgumentException("ID must contain only letters or digits");
        if (title == null || title.trim().isEmpty())
            throw new IllegalArgumentException("Title must not be empty");
        if (credit <= 0)
            throw new IllegalArgumentException("Credit must be greater than 0");

        this.id = id;
        this.title = title;
        this.credit = credit;
        this.department = department;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public int getCredit() { return credit; }
    public String getDepartment() { return department; }

    @Override
    public String toString() {
        return String.format("%-10s %-20s %-5d %-15s", id, title, credit, department);
    }
}
