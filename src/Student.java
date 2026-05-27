public class Student {
    private static int idCounter = 1;
    private int id;
    private String name;
    private double gpa;

    public Student() {
    }

    public Student(String name, double gpa) {
        this.id = idCounter++;
        this.name = name;
        this.gpa = gpa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public String getRank() {
        if (gpa >= 8.5) {
            return "Xuat sac";
        } else if (gpa >= 7.0) {
            return "Gioi";
        } else if (gpa >= 5.5) {
            return "Kha";
        } else {
            return "Trung binh / Yeu";
        }
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", gpa=" + gpa +
                '}';
    }
}
