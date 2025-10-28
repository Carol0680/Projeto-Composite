// Arquivo: Principal.java
public class Principal {
    public static void main(String[] args) {
        EmployeeComposite CEO = new EmployeeComposite("Rich", "CEO");

        EmployeeComposite managerSales = new EmployeeComposite("Joao", "Head Sales");
        EmployeeComposite managerMarketing = new EmployeeComposite("Maria", "Head Marketing");

        CEO.add(managerSales);
        CEO.add(managerMarketing);

        EmployeeLeaf emp1 = new EmployeeLeaf("Jose", "Sales");
        EmployeeLeaf emp2 = new EmployeeLeaf("Pedro", "Sales");
        managerSales.add(emp1);
        managerSales.add(emp2);

        EmployeeLeaf emp3 = new EmployeeLeaf("Huguinho", "Marketing");
        EmployeeLeaf emp4 = new EmployeeLeaf("Zezinho", "Marketing");
        managerMarketing.add(emp3);
        managerMarketing.add(emp4);

        System.out.println("--- Detalhes da Hierarquia ---");
        CEO.showDetails();
        System.out.println("---------------------------------");

        System.out.println("Count subordinates: " + CEO.getSubordinateCount());
        System.out.println("Count employees: " + CEO.getEmployeeCount());
    }
}