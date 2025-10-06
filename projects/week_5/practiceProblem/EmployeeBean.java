import java.io.Serializable;
import java.util.*;

public class EmployeeBean implements Serializable {
    private String employeeId;
    private String firstName;
    private String lastName;
    private double salary;
    private String department;
    private Date hireDate;
    private boolean isActive;

    public EmployeeBean(){}
    public EmployeeBean(String id,String f,String l,double s,String d,Date h,boolean a){
        this.employeeId=id;this.firstName=f;this.lastName=l;this.salary=s;this.department=d;this.hireDate=h;this.isActive=a;
    }
    public String getEmployeeId(){return employeeId;}
    public String getFirstName(){return firstName;}
    public String getLastName(){return lastName;}
    public double getSalary(){return salary;}
    public String getDepartment(){return department;}
    public Date getHireDate(){return hireDate;}
    public boolean isActive(){return isActive;}
    public void setEmployeeId(String id){this.employeeId=id;}
    public void setFirstName(String name){this.firstName=name;}
    public void setLastName(String name){this.lastName=name;}
    public void setSalary(double s){if(s>=0) this.salary=s;}
    public void setDepartment(String d){this.department=d;}
    public void setHireDate(Date h){this.hireDate=h;}
    public void setActive(boolean a){this.isActive=a;}
    public String getFullName(){return firstName+" "+lastName;}
    public int getYearsOfService(){Calendar c=Calendar.getInstance();int yearNow=c.get(Calendar.YEAR);c.setTime(hireDate);return yearNow-c.get(Calendar.YEAR);}
    public String getFormattedSalary(){return String.format("$%.2f",salary);}
    public void setFullName(String fullName){String[] parts=fullName.split(" ");this.firstName=parts[0];this.lastName=parts[1];}
    @Override
    public String toString(){return employeeId+" "+getFullName()+" "+salary+" "+department+" "+hireDate+" "+isActive;}
    @Override
    public boolean equals(Object o){if(this==o) return true; if(!(o instanceof EmployeeBean)) return false; EmployeeBean e=(EmployeeBean)o; return Objects.equals(employeeId,e.employeeId);}
    @Override
    public int hashCode(){return Objects.hash(employeeId);}
    public static void main(String[] args){
        EmployeeBean e1=new EmployeeBean();
        e1.setEmployeeId("E1");e1.setFirstName("John");e1.setLastName("Doe");e1.setSalary(5000);e1.setDepartment("IT");e1.setHireDate(new Date());e1.setActive(true);
        EmployeeBean e2=new EmployeeBean("E2","Alice","Smith",7000,"HR",new Date(),true);
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e1.getFullName());
        System.out.println(e2.getFormattedSalary());
    }
}
