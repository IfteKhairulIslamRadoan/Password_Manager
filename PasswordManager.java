package PasswordManager;

import java.util.Scanner;

public class PasswordManager {

    public static void main(String[] args) {
        
        Scanner sc=new Scanner (System.in);
        PasswordSaver saver =new PasswordSaver();
        while (true){
            System.out.println("Password Manager");
            System.out.println("1.Add Credential");
            System.out.println("2.View Credential");
            System.out.println("3.Delete Credential");
            System.out.println("4.Generate Password");
            System.out.println("5.Exit");
            System.out.print("Choose:");
            int choice =sc.nextInt();
            String line =sc.nextLine();
            
            switch (choice){
                case 1 -> {
                    System.out.println("Enter site name:");
                    String site =sc.nextLine();
                    System.out.println("Enter Password");
                    String pass=sc.nextLine();
                    if (passwordClass.isValidStructure(pass)) {
                        System.out.println("Strength: " + PasswordValidator.checkStrength(pass));
                        saver.addCredential(site, pass);
                        System.out.println("Saved!");
                    } else {
                        System.out.println("Password too short!");
                    }
                }
                case 2 -> saver.listCredentials();
                case 3 -> {
                    System.out.print("Enter site to delete: ");
                    String siteName = sc.nextLine();
                    saver.deleteCredential(siteName);
                }
                case 4 -> System.out.println("Generated: " + PasswordGenerator.generate());
                case 5 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid option.");
            
            }
        }
    }
    
}
