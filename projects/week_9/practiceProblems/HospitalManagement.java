class Hospital {
    private String name;

    public Hospital(String name) {
        this.name = name;
    }

    public class Department {
        private String deptName;

        public Department(String deptName) {
            this.deptName = deptName;
        }

        public void display() {
            System.out.println("Department: " + deptName + ", Hospital: " + name);
        }
    }

    public Department createDepartment(String deptName) {
        return new Department(deptName);
    }
}

public class HospitalManagement {
    public static void main(String[] args) {
        Hospital h1 = new Hospital("City Hospital");

        Hospital.Department d1 = h1.createDepartment("Cardiology");
        Hospital.Department d2 = h1.createDepartment("Neurology");

        d1.display();
        d2.display();
    }
}
