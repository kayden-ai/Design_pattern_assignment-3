import java.util.ArrayList;
import java.util.List;

abstract class OrganizationComponent {
    protected String name;

    public OrganizationComponent(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void add(OrganizationComponent component) {
        throw new UnsupportedOperationException();
    }

    public void remove(OrganizationComponent component) {
        throw new UnsupportedOperationException();
    }

    public abstract double getSalary();
    public abstract void printXML();
}

class Employee extends OrganizationComponent {
    private double salary;

    public Employee(String name, double salary) {
        super(name);
        this.salary = salary;
    }

    @Override
    public double getSalary() {
        return salary;
    }

    @Override
    public void printXML() {
        System.out.println("  <Employee name=\"" + name + "\" salary=\"" + salary + "\" />");
    }
}

class Department extends OrganizationComponent {
    private List<OrganizationComponent> children = new ArrayList<>();

    public Department(String name) {
        super(name);
    }

    @Override
    public void add(OrganizationComponent component) {
        children.add(component);
    }

    @Override
    public void remove(OrganizationComponent component) {
        children.remove(component);
    }

    @Override
    public double getSalary() {
        double total = 0;
        for (OrganizationComponent child : children) {
            total += child.getSalary();
        }
        return total;
    }

    @Override
    public void printXML() {
        System.out.println("<Department name=\"" + name + "\">");
        for (OrganizationComponent child : children) {
            child.printXML();
        }
        System.out.println("</Department>");
    }
}

public class assignment_3 {
    public static void main(String[] args) {
        OrganizationComponent headOffice = new Department("Head Office");
        OrganizationComponent engineering = new Department("Engineering");
        OrganizationComponent hr = new Department("Human Resources");

        OrganizationComponent emp1 = new Employee("Alice", 50000);
        OrganizationComponent emp2 = new Employee("Bob", 60000);
        OrganizationComponent emp3 = new Employee("Charlie", 45000);
        OrganizationComponent emp4 = new Employee("Diana", 120000);

        engineering.add(emp1);
        engineering.add(emp2);
        hr.add(emp3);

        headOffice.add(emp4);
        headOffice.add(engineering);
        headOffice.add(hr);

        System.out.println("XML Structure:");
        headOffice.printXML();

        System.out.println("\nTotal Salary: " + headOffice.getSalary());
    }
}