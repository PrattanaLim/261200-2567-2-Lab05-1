import java.io.*;
public static void main(String[] args) /*throws IOException*/ {
    User jonh = new User("Jonh",1954,2,18);
    jonh.displayInfo();
    Admin  nicolas = new Admin("Nicolas",1964,1,7);
    nicolas.displayInfo();
//    nicolas.displayInfo(true);
//    nicolas.displayInfo(false);
//    BufferedReader sin = new BufferedReader(new InputStreamReader(System.in));
//    System.out.print("กรุณากรอกชื่อของคุณ: ");
//    String name = sin.readLine();
//    jonh.displayInfo();


}