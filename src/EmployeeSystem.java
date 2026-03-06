public class EmployeeSystem {
    public static void main(String[] args) {
        Manager manager = new Manager("Asadbek", 250734, 4000000);
        Developer developer = new Developer("Bobur", 250102, 6000000);
        Intern intern = new Intern("Ruxshona", 250123, 4500000);
        System.out.println("Manager");
        manager.displayInfo();
        manager.assignTask("Prepare project report");
        manager.approveLeave("Bobur");
        System.out.println("\nDeveloper");
        developer.displayInfo();
        developer.writeCode();
        developer.fixBug();
        System.out.println("\nIntern");
        intern.displayInfo();
        intern.attendTraining();
        intern.submitReport();
    }
}
