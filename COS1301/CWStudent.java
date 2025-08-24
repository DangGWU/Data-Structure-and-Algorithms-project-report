package COS1301;

public class CWStudent {
    private String studentID;
    private String name;
    private CWCourse[] registeredCourses;
    private int registeredCount;
    private static final int MAX_COURSES = 10;

    public CWStudent(String studentID, String name) {
        this.studentID = studentID;
        this.name = name;
        this.registeredCourses = new CWCourse[MAX_COURSES];
        this.registeredCount = 0;
    }

    public String getStudentID() {
        return studentID;
    }

    public String getName() {
        return name;
    }

    public CWCourse[] getRegisteredCourses() {
        CWCourse[] temp = new CWCourse[registeredCount];
        for (int i = 0; i < registeredCount; i++) {
            temp[i] = registeredCourses[i];
        }
        return temp;
    }

    public boolean registerCourse(CWCourse course) {
        if (registeredCount >= MAX_COURSES) {
            return false;
        }
        for (int i = 0; i < registeredCount; i++) {
            if (registeredCourses[i] == course) {
                return false;
            }
        }
        registeredCourses[registeredCount] = course;
        registeredCount++;
        return true;
    }

    public boolean dropCourse(CWCourse course) {
        for (int i = 0; i < registeredCount; i++) {
            if (registeredCourses[i] == course) {
                for (int j = i; j < registeredCount - 1; j++) {
                    registeredCourses[j] = registeredCourses[j + 1];
                }
                registeredCourses[registeredCount - 1] = null;
                registeredCount--;
                return true;
            }
        }
        return false;
    }
}