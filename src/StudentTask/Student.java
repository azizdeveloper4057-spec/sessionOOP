package StudentTask;

public class Student {
    String name;
    int[] greats;

    public Student(String name, int[] greats) {
        this.name = name;
        this.greats = greats;
    }

    public double calculateAvarage() {
        int sum = 0;
        for (int i = 0; i < greats.length; i++) {
            sum += greats[i];

        }
        return (double) sum / greats.length;
    }

    public void printStudentInfo() {
        System.out.println("Имя студента: " + name);
        System.out.println("Средний балл: " + calculateAvarage());

    }
}