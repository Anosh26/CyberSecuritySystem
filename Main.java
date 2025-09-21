
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        ArrayList<ComputerSystem> systems = new ArrayList<>();
        systems.add(new ComputerSystem("192.168.1.1","system1","Desktop","Online"));
        systems.add(new ComputerSystem("192.168.1.2","system2","Desktop","Online"));
        systems.add(new ComputerSystem("192.168.1.3","system3","Desktop","Online"));

        SysAdmin admin = new SysAdmin("EMP101", "Ramesh");
        Ceo ceo =new Ceo("001", "Ranbir Singh");

        System.out.println("CEO DOING ADMIN TASK");
        ceo.regisNewIp("192.168.1.7", "system6", systems);

        System.out.println("Inheritance");
        admin.monitorSusActivity();
        ceo.monitorSusActivity();

        Scanner scan = new Scanner(System.in);
        int Choice;

        do {
            System.out.println("\n========= Cyber Security Dashboard =========");
            System.out.println("1. Display all computer systems");
            System.out.println("2. Register a new IP address (Admin Task)");
            System.out.println("3. Delete an inactive system");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            Choice = scan.nextInt();
            scan.nextLine();

            switch (Choice){
                case 1:
                System.out.println();
                for (ComputerSystem cs: systems){
                    cs.displayDetails();
                }
                break;

                case 2:
                System.out.println("Enter the IP: ");
                String ip = scan.nextLine();
                System.out.println("Enter the Host Name: ");
                String host = scan.nextLine();

                admin.regisNewIp(ip, host, systems);
                break;
                case 3:
                System.out.println("Enter the Host Name");
                String hostnm=scan.nextLine();
                boolean removed = systems.removeIf(cs -> cs.gethostname().equalsIgnoreCase(hostnm));

                 
                    if (removed) {
                        System.out.println("System " + hostnm + " deleted successfully.");
                    } else {
                        System.out.println("System not found or could not be deleted.");
                    }
                    break;
                    
                case 4:
                    System.out.println("Exiting dashboard. Stay secure! 🛡️");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (Choice != 4);

        scan.close();
    }
}