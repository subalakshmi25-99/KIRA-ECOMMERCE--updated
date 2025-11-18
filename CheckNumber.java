import java.util.Scanner;
class CheckNumber{
public static void main(String[]args){
Scanner scan=new Scanner(System.in);
System.out.println("enter the number");
int number=scan.nextInt();
if(number>0){
System.out.println( number +"is positive");
}
else if(number<0){
System.out.println( number +"is negative");
}
else if(number==0){
System.out.println("the number is zero");
}
else{
System.out.println("the number is invalid");
}}}