 package com.nt;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.controller.HospitalOperationsController;
import com.nt.model.Hospital;

@SpringBootApplication
public class BootIocProj05MiniProjectRealtimeDiApplication {

    public static void main(String[] args) {

        try (ConfigurableApplicationContext ctx =
                     SpringApplication.run(BootIocProj05MiniProjectRealtimeDiApplication.class, args);
             Scanner sc = new Scanner(System.in)) {

         
            System.out.println("Enter Hospital Name:");
            String name = sc.nextLine();
            System.out.println("Enter City:");
            String city = sc.nextLine();
            System.out.println("Enter Issue:");
            String issue = sc.nextLine();

            HospitalOperationsController controller =
                    ctx.getBean("hospitalController", HospitalOperationsController.class);

            List<Hospital> hospitals = controller.showHospitalPrice(name, city, issue);
            
            //after the user gives his input then if it matches from the table then get those from the table along with proice

            if (!hospitals.isEmpty()) {
                hospitals.forEach(hospital -> System.out.println(
                        "Hospital: " + hospital.getName() +
                        ", City: " + hospital.getCity() +
                        ", Issue: " + hospital.getIssue() +
                        ", Price: " + hospital.getPrice()
                ));
            } else {
                System.out.println("No hospital found with the given details.");
            }

            // Optional: if user wants to Insert(not recommended) 
            System.out.println("Do you want to add a new hospital? (yes/no)");
            String choice = sc.nextLine();
            if ("yes".equalsIgnoreCase(choice)) {
                System.out.println("Enter Hospital Name:");
                String newName = sc.nextLine();
                System.out.println("Enter City:");
                String newCity = sc.nextLine();
                System.out.println("Enter Issue:");
                String newIssue = sc.nextLine();
                System.out.println("Enter Price:");
                double price = sc.nextDouble();

                Hospital hospital = new Hospital(newName, newCity, newIssue, price);
                String msg = controller.doRegisterHospital(hospital);
                System.out.println(msg);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
