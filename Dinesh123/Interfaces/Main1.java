public class Main1 {
    public static void main(String[] args) {
        Personc[] group = new Personc[3];
        group[0] = new Personc("Ravi", 25, "Male");
        group[1] = new Personc("Sita", 30, "Female");
        group[2] = new Personc("Arjun", 40, "Male");

        System.out.println("All Person Details:");
        for (Personc p : group) {
            p.displayDetails(); // ✅ Show all details of each person
        }

        // Check who is elder
        if (group[1].isElderThan(group[0])) {
            System.out.println(group[1].getName() + " is elder than " + group[0].getName());
        }

        // Find eldest person in the group
        Personc eldest = Personc.findEldestPerson(group);
        System.out.println("Eldest Person in the Group: " + eldest.getName());
    }
}