public class Personc {
    // Attributes
    private String name;
    private int age;
    private String gender;

    // 1️⃣ Default Constructor
    public Personc() {
        this.name = "Unknown";
        this.age = 0;
        this.gender = "Unknown";
    }

    // 2️⃣ Constructor with only name
    public Personc(String name) {
        this.name = name;
        this.age = 0;
        this.gender = "Unknown";
    }

    // 3️⃣ Constructor with name and age
    public Personc(String name, int age) {
        this.name = name;
        this.age = age;
        this.gender = "Unknown";
    }

    // 4️⃣ Constructor with all details
    public Personc(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    // Getters
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setGender(String gender) { this.gender = gender; }

    // ✅ Method to check if current person is elder than another
    public boolean isElderThan(Personc otherPerson) {
        return this.age > otherPerson.age;
    }

    // ✅ Static method to find eldest person in a group (array)
    public static Personc findEldestPerson(Personc[] group) {
        if (group == null || group.length == 0) {
            return null;
        }

        Personc eldest = group[0];
        for (int i = 1; i < group.length; i++) {
            if (group[i].age > eldest.age) {
                eldest = group[i];
            }
        }
        return eldest;
    }

    // ✅ Method to display all details of a person
    public void displayDetails() {
        System.out.println("Name   : " + name);
        System.out.println("Age    : " + age);
        System.out.println("Gender : " + gender);
        System.out.println("----------------------------");
    }
}