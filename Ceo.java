public class Ceo extends SysAdmin{
    public Ceo(String employeeID,String name){
        super(employeeID,name);
    }
    @Override
    public void monitorSusActivity(){
        super.monitorSusActivity();
        System.out.println(name +" is Monitoring the Admin");
    } 

}
