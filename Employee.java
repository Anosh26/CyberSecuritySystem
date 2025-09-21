public class Employee {
    protected String employeeID;
    protected String name;

public Employee(String employeeID,String name){
    this.employeeID=employeeID;
    this.name=name;
}

public String getINFO(){
    return employeeID +" "+name;
}
public void monitorSusActivity(){
    System.out.println("Basic Employee Monitoring rights");
}
}
