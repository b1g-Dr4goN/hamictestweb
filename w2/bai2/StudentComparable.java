package w2.bai2;

public class StudentComparable implements Comparable<StudentComparable> {
    private String name;
    private double average;

    public StudentComparable(String name, double average) {
        this.name = name;
        this.average = average;
    }

    public String getName() {
        return this.name;
    }

    public double getAverage() {
        return this.average;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAverage(double average) {
        this.average = average;
    }

    @Override
    public String toString() {
        return "Student[name = " + name + ", average = " + average + "]";
    }

    @Override
    public int compareTo(StudentComparable other) {
        return Double.compare(this.average, other.average);
    }
}
