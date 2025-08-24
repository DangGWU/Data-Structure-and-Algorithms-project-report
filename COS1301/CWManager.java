package COS1301;

public class CWManager {
    private CWCourse[] courseList;
    private int courseCount;
    private static final int INITIAL_CAPACITY = 10;

    public CWManager() {
        this.courseList = new CWCourse[INITIAL_CAPACITY];
        this.courseCount = 0;
    }

    public void addCourse(CWCourse course) {
        if (courseCount >= courseList.length) {
            CWCourse[] newArray = new CWCourse[courseList.length * 2];
            for (int i = 0; i < courseList.length; i++) {
                newArray[i] = courseList[i];
            }
            courseList = newArray;
        }
        courseList[courseCount] = course;
        courseCount++;
    }

    public void addCourseFromUser(String courseID, String courseName, String instructor, int capacity) {
        if (searchByID(courseID) != null) {
            System.out.println("Course with this ID already exists. Cannot add.");
            return;
        }

        CWCourse newCourse = new CWCourse(courseID.toUpperCase(), courseName, instructor, capacity);
        addCourse(newCourse);
        System.out.println("New course '" + newCourse.getCourseName() + "' added successfully.");
    }

    public void displayCourses() {
        System.out.println("Available Courses:");
        for (int i = 0; i < courseCount; i++) {
            System.out.println(courseList[i]);
        }
    }

    public boolean registerCourse(CWStudent student, String courseID) {
        CWCourse course = searchByID(courseID);
        if (course == null) {
            System.out.println("Course not found. Please check the Course ID.");
            return false;
        }
        if (!course.hasSpace()) {
            System.out.println("Course is full. Cannot register at this time.");
            return false;
        }
        if (student.registerCourse(course)) {
            course.enrollStudent();
            System.out.println("Successfully registered for " + course.getCourseName());
            return true;
        } else {
            System.out.println("You are already registered for this course.");
            return false;
        }
    }

    public boolean dropCourse(CWStudent student, String courseID) {
        CWCourse course = searchByID(courseID);
        if (course == null) {
            System.out.println("Course not found. Please check the Course ID.");
            return false;
        }
        if (student.dropCourse(course)) {
            course.dropStudent();
            System.out.println("Successfully dropped " + course.getCourseName());
            return true;
        } else {
            System.out.println("You are not registered for this course.");
            return false;
        }
    }

    public CWCourse searchByID(String courseID) {
        for (int i = 0; i < courseCount; i++) {
            if (courseList[i].getCourseID().equalsIgnoreCase(courseID)) {
                return courseList[i];
            }
        }
        return null;
    }

    public CWCourse[] searchByName(String courseName) {
        CWCourse[] tempResults = new CWCourse[courseCount];
        int resultCount = 0;
        for (int i = 0; i < courseCount; i++) {
            if (courseList[i].getCourseName().toLowerCase().contains(courseName.toLowerCase())) {
                tempResults[resultCount] = courseList[i];
                resultCount++;
            }
        }

        CWCourse[] results = new CWCourse[resultCount];
        for (int i = 0; i < resultCount; i++) {
            results[i] = tempResults[i];
        }
        return results;
    }
}