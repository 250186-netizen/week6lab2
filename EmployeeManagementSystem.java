import java.util.ArrayList;
import java.util.List;

class Employee {
    protected String name;
    protected String employeeID;
    protected double salary;

    public Employee(String name, String employeeID, double salary) {
        this.name       = name;
        this.employeeID = employeeID;
        this.salary     = salary;
    }

    public void displayInfo() {
        System.out.println("  Name        : " + name);
        System.out.println("  Employee ID : " + employeeID);
        System.out.printf ("  Salary      : $%.2f%n", salary);

    }
}

class Manager extends Employee {

    private List<String> assignedTasks  = new ArrayList<>();
    private List<String> approvedLeaves = new ArrayList<>();

    public Manager(String name, String employeeID, double salary) {
        super(name, employeeID, salary);
    }

    public void assignTask(String task, String toEmployee) {
        String record = task + " → " + toEmployee;
        assignedTasks.add(record);
        System.out.println(" Task assigned   : \"" + task
                + "\" to " + toEmployee);
    }

    public void approveLeave(String employeeName, String reason) {
        String record = employeeName + " (" + reason + ")";
        approvedLeaves.add(record);
        System.out.println(" Leave approved  : " + employeeName
                + " — Reason: " + reason);
    }

    public void showAssignedTasks() {
        System.out.println(" Tasks assigned by " + name + ":");
        if (assignedTasks.isEmpty()) {
            System.out.println("            (none)");
        } else {
            for (String t : assignedTasks)
                System.out.println("            • " + t);
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("\n=== Manager Info ===");
        super.displayInfo();
        System.out.println("  Role        : Manager");
    }
}

class Developer extends Employee {

    private String programmingLanguage;
    private List<String> completedFeatures = new ArrayList<>();
    private List<String> fixedBugs         = new ArrayList<>();

    public Developer(String name, String employeeID, double salary,
                     String programmingLanguage) {
        super(name, employeeID, salary);
        this.programmingLanguage = programmingLanguage;
    }

    public void writeCode(String feature) {
        completedFeatures.add(feature);
        System.out.println(" Code written    : Feature \"" + feature
                + "\" in " + programmingLanguage);
    }

    public void fixBug(String bugID, String description) {
        String record = bugID + ": " + description;
        fixedBugs.add(record);
        System.out.println(" Bug fixed       : [" + bugID + "] "
                + description);
    }

    public void showWorkSummary() {
        System.out.println(" Work summary for " + name + ":");
        System.out.println("            Features completed : " + completedFeatures.size());
        System.out.println("            Bugs fixed         : " + fixedBugs.size());
    }

    @Override
    public void displayInfo() {
        System.out.println("\n=== Developer Info ===");
        super.displayInfo();
        System.out.println("  Role        : Developer");
        System.out.println("  Language    : " + programmingLanguage);
    }
}

class Intern extends Employee {

    private String department;
    private List<String> trainingsAttended = new ArrayList<>();
    private List<String> submittedReports  = new ArrayList<>();

    public Intern(String name, String employeeID, double salary, String department) {
        super(name, employeeID, salary);
        this.department = department;
    }

    public void attendTraining(String trainingName) {
        trainingsAttended.add(trainingName);
        System.out.println(" Training attended: \"" + trainingName
                + "\" by " + name);
    }

    public void submitReport(String reportTitle) {
        submittedReports.add(reportTitle);
        System.out.println(" Report submitted : \"" + reportTitle
                + "\" by " + name);
    }

    public void showProgress() {
        System.out.println(" Progress for " + name + ":");
        System.out.println("            Trainings attended : " + trainingsAttended.size());
        System.out.println("            Reports submitted  : " + submittedReports.size());

        if (!trainingsAttended.isEmpty()) {
            System.out.println("            Trainings:");
            for (String t : trainingsAttended)
                System.out.println("              • " + t);
        }
        if (!submittedReports.isEmpty()) {
            System.out.println("            Reports:");
            for (String r : submittedReports)
                System.out.println("              • " + r);
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("\n=== Intern Info ===");
        super.displayInfo();
        System.out.println("  Role        : Intern");
        System.out.println("  Department  : " + department);
    }
}

public class EmployeeManagementSystem {

    public static void main(String[] args) {

        Manager   manager   = new Manager  ("Sarah Connor",  "MGR-001", 95000.00);
        Developer developer = new Developer("John Doe",      "DEV-101", 80000.00, "Java");
        Developer developer2= new Developer("Jane Smith",    "DEV-102", 82000.00, "Python");
        Intern    intern    = new Intern   ("Mike Brown",    "INT-201", 25000.00, "Engineering");

        manager.displayInfo();
        developer.displayInfo();
        developer2.displayInfo();
        intern.displayInfo();

        System.out.println("\n══════════ MANAGER ACTIONS ════════════");
        manager.assignTask("Design login module",       developer.name);
        manager.assignTask("Write unit tests",          developer2.name);
        manager.assignTask("Prepare onboarding report", intern.name);
        manager.approveLeave(developer.name,  "Medical emergency");
        manager.approveLeave(intern.name,     "Personal reason");
        manager.showAssignedTasks();

        System.out.println("\n══════════ DEVELOPER ACTIONS ══════════");
        developer.writeCode("User Authentication");
        developer.writeCode("Dashboard UI");
        developer.fixBug("BUG-042", "Null pointer in login flow");
        developer.fixBug("BUG-057", "Incorrect salary calculation");
        developer.showWorkSummary();

        System.out.println();
        developer2.writeCode("Data Analysis Pipeline");
        developer2.fixBug("BUG-061", "CSV parser skipping last row");
        developer2.showWorkSummary();

        System.out.println("\n══════════ INTERN ACTIONS ══════════════");
        intern.attendTraining("Java Fundamentals");
        intern.attendTraining("Agile & Scrum Methodology");
        intern.attendTraining("Code Review Best Practices");
        intern.submitReport("Week 1 Progress Report");
        intern.submitReport("Database Schema Analysis");
        intern.showProgress();

        System.out.println("\n══════════ SALARY SUMMARY ══════════════");
        Employee[] allEmployees = { manager, developer, developer2, intern };
        double totalPayroll = 0;
        System.out.printf("%-20s %-12s %10s%n", "Name", "ID", "Salary");
        System.out.println("─".repeat(45));
        for (Employee e : allEmployees) {
            System.out.printf("%-20s %-12s $%,10.2f%n",
                    e.name, e.employeeID, e.salary);
            totalPayroll += e.salary;
        }
        System.out.println("─".repeat(45));
        System.out.printf("%-20s %-12s $%,10.2f%n", "TOTAL PAYROLL", "", totalPayroll);
    }
}