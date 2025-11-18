import java.util.Scanner;
class elseif{
public static void main(String[]args){
String email="suba@gmail.com";
int actualpassword=4545;
Scanner scan=new Scanner(System.in);
System.out.println("enter the emailid");
String useremail=scan.nextLine();
System.out.println("enter the password");
int userenterpassword=scan.nextInt();
if(email.equals(useremail)){
if(actualpassword==userenterpassword){
System.out.println("Login Successfully");
}
else{
System.out.println("password is wrong");
}
}
else{
System.out.println("Email is wrong");
}
}
}
