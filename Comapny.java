public class Comapny {

    // Base Class
    static class Employee {
        public String EmyName;
        public int EmyId;

        Employee(String name, int id) {
            this.EmyName = name;
            this.EmyId = id;
        }

        public void display() {
            System.out.println("Name : " + EmyName + " ID : " + EmyId);
        }
    }

    // Developer
    static class Developer extends Employee {
        private String progLanguage;

        Developer(String name, int id, String lang) {
            super(name, id);
            this.progLanguage = lang;
        }

        public void show() {
            System.out.printf("Name: %s | ID: %d | Language: %s\n", EmyName, EmyId, progLanguage);
        }
    }

    // Executive
    static class Executive extends Employee {
        Executive(String name, int id) {
            super(name, id);
        }

        public void makeExeDecision() {
            System.out.println(EmyName + " makes executive decisions");
        }
    }

    // CEO
    static class CEO extends Executive {
        CEO(String name, int id) {
            super(name, id);
        }

        public void leadCompany() {
            System.out.println(EmyName + " leads the company");
        }
    }

    // HR Manager
    static class HRManager extends Employee {
        HRManager(String name, int id) {
            super(name, id);
        }

        public void handleHRDuties() {
            System.out.println(EmyName + " handles HR duties");
        }
    }

    // HR Director
    static class HRDirector extends HRManager {
        HRDirector(String name, int id) {
            super(name, id);
        }

        public void manageHRDep() {
            System.out.println(EmyName + " manages HR department");
        }
    }

    // Sales Manager
    static class SalesManager extends Employee {
        SalesManager(String name, int id) {
            super(name, id);
        }

        public void boostSales() {
            System.out.println(EmyName + " boosts sales");
        }
    }

    // Marketing Manager
    static class MarketingManager extends Employee {
        MarketingManager(String name, int id) {
            super(name, id);
        }

        public void createMarketingStrategy() {
            System.out.println(EmyName + " creates marketing strategy");
        }
    }

    // Business Development Manager (child of SalesManager)
    static class BusinessDevelopmentManager extends SalesManager {
        BusinessDevelopmentManager(String name, int id) {
            super(name, id);
        }

        public void coordinateBusinessDev() {
            System.out.println(EmyName + " coordinates business development");
        }
    }

    // TechLead
    static class TechLead extends Employee {
        TechLead(String name, int id) {
            super(name, id);
        }

        public void displayInfo() {
            System.out.println("Tech Lead: " + EmyName);
        }
    }

    // Project Manager (child of TechLead)
    static class ProjectManager extends TechLead {
        ProjectManager(String name, int id) {
            super(name, id);
        }

        public void manageProject() {
            System.out.println(EmyName + " manages project");
        }
    }

    // Team Lead (child of TechLead)
    static class TeamLead extends TechLead {
        TeamLead(String name, int id) {
            super(name, id);
        }

        public void leadTeam() {
            System.out.println(EmyName + " leads team");
        }
    }

    // Main Method (Testing)
    public static void main(String[] args) {

        Developer dev = new Developer("Vivek", 101, "Java");
        dev.show();

        CEO ceo = new CEO("Rohit", 1);
        ceo.leadCompany();

        HRDirector hr = new HRDirector("Anita", 201);
        hr.manageHRDep();

        SalesManager sm = new SalesManager("Raj", 301);
        sm.boostSales();

        BusinessDevelopmentManager bdm = new BusinessDevelopmentManager("Karan", 302);
        bdm.coordinateBusinessDev();

        ProjectManager pm = new ProjectManager("Neha", 401);
        pm.manageProject();

        TeamLead tl = new TeamLead("Amit", 402);
        tl.leadTeam();
    }
}