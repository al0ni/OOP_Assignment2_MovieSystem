public class Viewer {
    private String name;
    private int age;
    private boolean isStudent;

    public Viewer(String name, int age, boolean isStudent) {
        this.name = name;
        this.age = age;
        this.isStudent = isStudent;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public boolean isStudent() {
        return isStudent;
    }
    public void setStudent(boolean student) {
        this.isStudent = student;
    }

    public void printViewer() {
        if (isStudent) {
            System.out.println(name + ", age: " + age + " (student)");
        } else {
            System.out.println(name + ", age: " + age);
        }
    }

    @Override
    public String toString() {
        if (isStudent) {
            return name + ", age: " + age + " (student)";
        } else {
            return name + ", age: " + age;
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Viewer)) {
            return false;
        }

        Viewer other = (Viewer) obj;
        return name.equalsIgnoreCase(other.name);
    }

    @Override
    public int hashCode() {
        return name.toLowerCase().hashCode();
    }
}
