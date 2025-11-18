class MethodOverLoad{
public static void sum(int a,int b,int c){
System.out.println("from the first sum method");
System.out.println(a+b+c);
}
public static void sum(int a,int b){
System.out.println("from the second sum method");
System.out.println(a+b);
}
public static void sum(int a,double b){
System.out.println("from the third sum method");
System.out.println(a+b);
}
public static void sum(double a,double b){
System.out.println("from the fourth sum method");
System.out.println(a+b);
}
public static void sum(double a,int b){
System.out.println("from the fifth sum method");
System.out.println(a+b);
}
public static void main(String[]args){
//sum(20.5,20.5,20.5);
sum(5,2);
sum(5,2,4);
sum(20.5,5);
sum(5,20.5);
sum(20.5,20.5);
}}