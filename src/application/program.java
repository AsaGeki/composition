package application;

import entities.Contract;
import entities.Department;
import entities.Worker;
import entities.enums.WorkLevel;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class program {

    public static void main(String[] args) throws ParseException {
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdf2 = new SimpleDateFormat("MM/yyyy");
        
        System.out.print("Enter department's name: ");
            String departmentName = sc.nextLine();
            System.out.println("");

        System.out.println("Enter worker data: ");

        System.out.print("Name: ");
            String name = sc.nextLine();

        System.out.print("Level: ");
            String level = sc.nextLine();

        System.out.print("Base salary: ");
            double baseSalary = sc.nextDouble();
            sc.nextLine();

        Worker worker = new Worker(
            name,
            WorkLevel.valueOf(level),
            baseSalary,
            new Department(departmentName)
        );

        System.out.println("");

        System.out.print("How many contracts to this worker?");
            int n = sc.nextInt();

        for(int i = 0 ; i < n ; i++) {
            System.out.printf("Enter contract #%d data:\n", i+1);

            System.out.print("Date (DD/MM/YYYY): ");
                Date date = sdf1.parse(sc.nextLine());

            System.out.print("Value per hour: ");
                double value = sc.nextDouble();
            
            System.out.print("Duration(hours): ");
                int hours = sc.nextInt();

            Contract contract = new Contract(date, value, hours);
            worker.addContract(contract);
        }

        System.out.println("");

        System.out.print("Enter month and year to calculate income(MM/YYYY):");
            Date ample = sdf2.parse(sc.nextLine());
        
        
        System.out.printf("Name: %s\nDepartment: %s\nIncomefor: %.2f", worker.getName(), worker.getDepartment().getName(), worker.income(ample));

        sc.close();
    }

}
