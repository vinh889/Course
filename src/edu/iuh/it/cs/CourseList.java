
/**
 * @description: Lớp này quản lý danh sách các khóa học trong trường đại học.
 */
package edu.iuh.it.cs;
import java.util.Arrays;

public class CourseList {
    private Course[] courses;
    private int count;

    public CourseList(int size) {
        if (size <= 0)
            throw new IllegalArgumentException("Length of the array must be greater than 0");
        courses = new Course[size];
        count = 0;
    }

    public boolean addCourse(Course c) {
        if (count == courses.length) {
            System.out.println("Course list is full!");
            return false;
        }
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equals(c.getId())) {
                System.out.println("Error: Course ID already exists!");
                return false;
            }
        }
        courses[count++] = c;
        return true;
    }

    public Course[] getCourses() {
        return Arrays.copyOf(courses, count);
    }

    public boolean removeCourse(String id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equals(id)) {
                for (int j = i; j < count - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                courses[--count] = null;
                return true;
            }
        }
        System.out.println("Error: Course ID not found!");
        return false;
    }

    public Course findById(String id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equals(id)) return courses[i];
        }
        return null;
    }

    public Course[] findByTitle(String title) {
        Course[] result = new Course[count];
        int k = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].getTitle().toLowerCase().contains(title.toLowerCase())) {
                result[k++] = courses[i];
            }
        }
        return (k == 0) ? null : Arrays.copyOf(result, k);
    }

    public Course[] findByDepartment(String dept) {
        Course[] result = new Course[count];
        int k = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].getDepartment().equalsIgnoreCase(dept)) {
                result[k++] = courses[i];
            }
        }
        return (k == 0) ? null : Arrays.copyOf(result, k);
    }

    public Course[] sortByTitle() {
        Course[] sorted = Arrays.copyOf(courses, count);
        Arrays.sort(sorted, (c1, c2) -> c1.getTitle().compareToIgnoreCase(c2.getTitle()));
        return sorted;
    }

    public Course[] findMaxCreditCourses() {
        int max = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].getCredit() > max) max = courses[i].getCredit();
        }
        int k = 0;
        Course[] result = new Course[count];
        for (int i = 0; i < count; i++) {
            if (courses[i].getCredit() == max) result[k++] = courses[i];
        }
        return Arrays.copyOf(result, k);
    }

    public String findDepartmentWithMostCourses() {
        if (count == 0) return null;
        String[] depts = new String[count];
        int[] freq = new int[count];
        int unique = 0;

        for (int i = 0; i < count; i++) {
            String dept = courses[i].getDepartment();
            int idx = -1;
            for (int j = 0; j < unique; j++) {
                if (depts[j].equals(dept)) { idx = j; break; }
            }
            if (idx == -1) {
                depts[unique] = dept;
                freq[unique] = 1;
                unique++;
            } else {
                freq[idx]++;
            }
        }

        int maxIdx = 0;
        for (int i = 1; i < unique; i++) {
            if (freq[i] > freq[maxIdx]) maxIdx = i;
        }
        return depts[maxIdx];
    }
}