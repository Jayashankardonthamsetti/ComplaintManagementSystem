package main;

import dao.ComplaintDAO;
import dao.OfficerDAO;
import dao.UserDAO;

import java.sql.Date;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();
        OfficerDAO officerDAO = new OfficerDAO();
        ComplaintDAO complaintDAO = new ComplaintDAO();

        while (true) {

            System.out.println("\n========== Complaint Management System ==========");
            System.out.println("1. Add User");
            System.out.println("2. View Users");
            System.out.println("3. Update User");
            System.out.println("4. Delete User");
            System.out.println("5. Add Officer");
            System.out.println("6. View Officers");
            System.out.println("7. Update Officer");
            System.out.println("8. Delete Officer");
            System.out.println("9. Register Complaint");
            System.out.println("10. View Complaints");
            System.out.println("11. Assign Officer");
            System.out.println("12. Update Complaint Status");
            System.out.println("13. Delete Complaint");
            System.out.println("14. Exit");

            System.out.print("\nEnter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Address: ");
                    String address = sc.nextLine();

                    userDAO.addUser(name, phone, email, address);
                    break;

                case 2:

                    userDAO.viewUsers();
                    break;

                case 3:

                    System.out.print("User ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Phone: ");
                    phone = sc.nextLine();

                    System.out.print("New Email: ");
                    email = sc.nextLine();

                    System.out.print("New Address: ");
                    address = sc.nextLine();

                    userDAO.updateUser(uid, phone, email, address);
                    break;

                case 4:

                    System.out.print("User ID: ");
                    uid = sc.nextInt();

                    userDAO.deleteUser(uid);
                    break;

                case 5:

                    System.out.print("Officer Name: ");
                    String officerName = sc.nextLine();

                    System.out.print("Department: ");
                    String department = sc.nextLine();

                    System.out.print("Phone: ");
                    phone = sc.nextLine();

                    officerDAO.addOfficer(officerName, department, phone);
                    break;

                case 6:

                    officerDAO.viewOfficers();
                    break;

                case 7:

                    System.out.print("Officer ID: ");
                    int officerId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Department: ");
                    department = sc.nextLine();

                    System.out.print("New Phone: ");
                    phone = sc.nextLine();

                    officerDAO.updateOfficer(officerId, department, phone);
                    break;

                case 8:

                    System.out.print("Officer ID: ");
                    officerId = sc.nextInt();

                    officerDAO.deleteOfficer(officerId);
                    break;

                case 9:

                    System.out.print("User ID: ");
                    int userId = sc.nextInt();

                    System.out.print("Officer ID: ");
                    officerId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Complaint Type: ");
                    String type = sc.nextLine();

                    System.out.print("Description: ");
                    String description = sc.nextLine();

                    System.out.print("Complaint Date (yyyy-mm-dd): ");
                    String date = sc.nextLine();

                    System.out.print("Status: ");
                    String status = sc.nextLine();

                    complaintDAO.registerComplaint(
                            userId,
                            officerId,
                            type,
                            description,
                            Date.valueOf(date),
                            status
                    );

                    break;

                case 10:

                    complaintDAO.viewComplaints();
                    break;

                case 11:

                    System.out.print("Complaint ID: ");
                    int complaintId = sc.nextInt();

                    System.out.print("Officer ID: ");
                    officerId = sc.nextInt();

                    complaintDAO.assignOfficer(complaintId, officerId);
                    break;

                case 12:

                    System.out.print("Complaint ID: ");
                    complaintId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Status: ");
                    status = sc.nextLine();

                    complaintDAO.updateComplaintStatus(complaintId, status);
                    break;

                case 13:

                    System.out.print("Complaint ID: ");
                    complaintId = sc.nextInt();

                    complaintDAO.deleteComplaint(complaintId);
                    break;

                case 14:

                    System.out.println("Thank You");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}