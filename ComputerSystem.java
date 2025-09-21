public class ComputerSystem {
    private final String ipaddress;
    private final String hostname;
    private final String device_type;
    private final String status;

    public ComputerSystem(){
        this.ipaddress = "0.0.0.0";
        this.hostname ="default-host";
        this.device_type="Unknown";
        this.status="Offline";
    }
    
    public ComputerSystem(String ip,String hostnm){
        this.ipaddress = ip;
        this.hostname =hostnm;
        this.device_type="Desktop";
        this.status="Online";
    }
    public ComputerSystem(String ip,String hostnm,String type,String stat){
        this.ipaddress = ip;
        this.hostname =hostnm;
        this.device_type=type;
        this.status=stat;
    }
    public String getip(){
        return ipaddress;
    }
    public String gethostname(){
        return hostname;
    }
    public void displayDetails(){
        System.out.println("Host Name: "+hostname+"\nIP Address: "+ipaddress+"\nDevice Type: "+device_type+"\nStatus: "+status);
    }
}