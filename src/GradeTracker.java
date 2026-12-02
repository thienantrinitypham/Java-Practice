class Student {
    private String name;
    private int age;
    private int[] scores;

    public Student(String name, int age, int[] scores) {
        this.name = name;
        this.age = age;
        this.scores = scores;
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

    public int[] getScores() {
        return scores;
    }
}

public class GradeTracker {
    public static void main(String[] args) {
        int[][] scoreRecords = {
            {88, 92, 95},
            {76, 81},
            {90, 85, 89, 94}
        };

        Student[] students = {
            new Student("Alice", 20, scoreRecords[0]),
            new Student("Bob", 21, scoreRecords[1]),
            new Student("Charlie", 19, scoreRecords[2])
        };

        for (Student student : students) {
            String name = student.getName();
            System.out.println("Student: " + name + ", Age: " + student.getAge());
            
            System.out.print("Scores: ");
            for (int score : student.getScores()) {
                System.out.print(score + " ");
            }
            System.out.println("\n");
        }
    }
}