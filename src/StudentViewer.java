public class StudentViewer extends Viewer {
    private String studentId;

    public StudentViewer(String name, int age, String studentId) {
        super(name, age, true);
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    @Override
    public String toString() {
        return getName() + ", age: " + getAge() + " (student ID: " + studentId + ")";
    }
}
