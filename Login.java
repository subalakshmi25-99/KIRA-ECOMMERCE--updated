import java.util.Scanner;
class Login{
public static void main(String[]args){
String useremail="aarthi0@gmail.com";
int userpassword=2826;
Scanner scan=new Scanner(System.in);
System.out.println("enter your email");
String email=scan.nextLine();
System.out.println("enter your password");
int password=scan.nextInt();
if(useremail.equals(email)){
	if(userpassword==password){
	System.out.println("login successful");
	}
	else{
	System.out.println("invalid password");
	}
}
else{
System.out.println("invalid email");
}
}
}