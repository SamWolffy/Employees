import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Employees> list = new ArrayList<>();

        int n = 0;
        System.out.println("How many employees will be registered?");
        n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("Employeed #" + (i + 1));
            System.out.println("ID");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Name");
            String name = sc.nextLine();

            System.out.println("Salary");
            double salary = sc.nextDouble();
            sc.nextLine();

            Employees emp = new Employees(id, name, salary);
            list.add(emp);
        }

        System.out.println("The employeed id that will have salary increase: ");
        int idIncrease = sc.nextInt();

        //procurar na lista
        Employees emp = list.stream().filter(x -> x.getId() == idIncrease).findFirst().orElse(null);

        if (emp == null) {
            System.out.println("This id does not exist!");
        } else {
            System.out.println("Enter the percentage: ");
            double percent = sc.nextDouble();

            emp.increaseSalary(percent); // aumenta o salário do funcionário selecionado
        }

        System.out.println("List of employees:");
        for (Employees e : list) {
            System.out.println(e);
        }

        sc.close();
    }
}