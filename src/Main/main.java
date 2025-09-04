/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Main;

import Config.config;
import java.util.Scanner;

/**
 *
 * @author PC 22
 */
public class main {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        config conf = new config();
       
        System.out.println("WELCOME TO PET CARE APPOINTMENT SYSTEM!");
        System.out.println("1. Users");
        System.out.println("2. Services");
        System.out.println("3. Appointments");
        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();
       
        switch(choice){
            case 1:
                System.out.println("1. Add Users");
                System.out.println("2. View Users");
                System.out.println("3. Update Users");
                System.out.println("4. Delete Users");
                System.out.println("5. Back");
                System.out.print("Enter Action: ");
                int action = sc.nextInt();
                switch(action){
                    case 1:
                        System.out.println("Enter name: ");
                        String name = sc.next();
                        System.out.println("Enter Contact Number: ");
                        String number = sc.next();
                        System.out.println("Enter User type (Pet_Owner, Veterinarian, Staff, Admin): ");
                        String type = sc.next();
                        System.out.println("Enter Address: ");
                        String address = sc.next();
                       
                        String sql = "INSERT INTO tbl_user (u_name, u_no, u_type, u_add) VALUES"
                                + "(?, ?, ?, ?)";
                       
                        conf.addRecord(sql, name, number, type, address);
                       
                       
                       
                        break;
                       
                }
               
                break;
               
        }
   
    }
}
