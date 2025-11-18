import java.util.Scanner;
class atmmachine{
public static void main(String[]args){
int actualpassword=7051;
double accountbalance=5000;
Scanner scan=new Scanner(System.in);
System.out.println("enter the password");
int userenterpassword=scan.nextInt();
System.out.println("enter the amount");
double amount=scan.nextDouble();
if(actualpassword==userenterpassword){
if(amount<accountbalance){
accountbalance-=amount;
System.out.println("transaction success");
System.out.println("accountbalance"+accountbalance);
}
else{
System.out.println("insufficient fund");
}
}
else{
System.out.println("incorrect password");
}
}
}