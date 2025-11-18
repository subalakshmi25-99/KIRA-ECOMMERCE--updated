import java.util.Scanner;
class num{
public static void main(String[]args){
Scanner scan=new Scanner(System.in);
System.out.println("enter the number");
int num=scan.nextInt();
if(num>0){
System.out.println("positive number");
}
else if(num<0){
System.out.println("negative number");
}
else{
System.out.println("number is zero");
}
}
}