package edu.iuh.fit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class CourseList {
    private List<Course> courses;

    public CourseList(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Length of the array must be greater than 0");
        }
        this.courses = new ArrayList<>(capacity);
    }

    public boolean addCourse(Course course) {
        for (Course c : courses) {
            if (c.getId().equalsIgnoreCase(course.getId())) {
                System.out.println("Error: Course ID already exists!");
                return false;
            }
        }
        courses.add(course);
        return true;
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    public boolean removeCourse(String id) {
        for (Course c : courses) {
            if (c.getId().equalsIgnoreCase(id)) {
                courses.remove(c);
                return true;
            }
        }
        System.out.println("Error: Course ID not found!");
        return false;
    }

    public Course findById(String id) {
        for (Course c : courses) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    public List<Course> findByTitle(String keyword) {
        List<Course> result = courses.stream()
                .filter(c -> c.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
        return result.isEmpty() ? null : result;
    }

    public List<Course> findByDepartment(String dept) {
        List<Course> result = courses.stream()
                .filter(c -> c.getDepartment().equalsIgnoreCase(dept))
                .collect(Collectors.toList());
        return result.isEmpty() ? null : result;
    }

    public List<Course> sortByTitle() {
        return courses.stream()
                .sorted(Comparator.comparing(Course::getTitle, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public List<Course> findMaxCreditCourses() {
        int max = courses.stream().mapToInt(Course::getCredit).max().orElse(-1);
        return courses.stream().filter(c -> c.getCredit() == max).collect(Collectors.toList());
    }

    public String findDepartmentWithMostCourses() {
        return courses.stream()
                .collect(Collectors.groupingBy(Course::getDepartment, Collectors.counting()))
                .entrySet().stream()
                .max(Comparator.comparingLong(e -> e.getValue()))
                .map(e -> e.getKey())
                .orElse(null);
    }
}

/**
 * @description: This class represents a Rectangle with length and width
 * @author: Nguyen Thi Xuan Thao
 * @version: 1.0
 * @created: 28 thg 8, 2025 13:46:59
 */
