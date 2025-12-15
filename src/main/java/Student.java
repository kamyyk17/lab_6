public class Student {
    private String name;
    private int age;
    private String dateOfBirth;

    public Student(String name, int age, String dateOfBirth) {
        this.name = name;
        this.age = age;
        this.dateOfBirth = dateOfBirth;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Imię: " + name +
               ", Wiek: " + age +
               ", Data urodzenia: " + dateOfBirth;
    }
}