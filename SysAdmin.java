import java.util.ArrayList;
public class SysAdmin extends Employee {
    public SysAdmin(String employeeID,String name ){
        super(employeeID,name);
    }

    @Override
    public void monitorSusActivity(){
        System.out.println("The Admin Is Monitoring the Employees");
    }
    public void regisNewIp(String ipaddress, String hostname, ArrayList<ComputerSystem> systems ){  
        System.out.println("\n-> Admin " + this.name + " is registering new system: " + hostname);
        systems.add(new ComputerSystem(ipaddress, hostname, "Desktop", "Active"));
        System.out.println("System " + hostname + " registered successfully.");

    }
    public void regisNewIp(String ipaddress, String hostname, String type, ArrayList<ComputerSystem> systems) {
        System.out.println("\n-> Admin " + this.name + " is registering new system with type: " + hostname);
        systems.add(new ComputerSystem(ipaddress, hostname, type, "Active"));
        System.out.println("System " + hostname + " registered successfully.");
    }

}
