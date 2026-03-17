import java.util.*;

class Employee {
    int eno;
    String ename;
    int salary;

    public void read() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the employee id:");
        this.eno = sc.nextInt();
        sc.nextLine(); 

        System.out.println("Enter the employee name:");
        this.ename = sc.nextLine();

        System.out.println("Enter the employee salary:");
        this.salary = sc.nextInt();
    }

    public void display() {
        System.out.println("Employee id: " + this.eno);
        System.out.println("Employee name: " + this.ename);
        System.out.println("Employee salary: " + this.salary);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of employees:");
        int n = sc.nextInt();

        Employee emp[] = new Employee[n];

        for (int i = 0; i < n; i++) {
            emp[i] = new Employee();
            emp[i].read();
        }

        System.out.println("Search Section");

        while (true) {
            System.out.print("Enter the id to search (or -1 to exit): ");
            int no = sc.nextInt();

            if (no == -1)
                break;

            boolean found = false;

            for (int i = 0; i < n; i++) {
                if (emp[i].eno == no) {
                    emp[i].display();
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Employee not found");
            }
        }
    }
}
