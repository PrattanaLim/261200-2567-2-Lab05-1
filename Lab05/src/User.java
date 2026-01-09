import java.time.LocalDate;

public class User {
    protected String name;
    protected LocalDate dob;

    public User(){
        name = null;
        dob = LocalDate.now();
    }
    public User(String n,int year,int mon,int date){
        name = n;
        dob = LocalDate.of(year,mon,date);
    }
    public void displayInfo(){
        System.out.println(name+" "+dob);
    }
}
