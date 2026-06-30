import java.util.*;
public class main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int st=sc.nextInt();
        int end=sc.nextInt();
        for (int num=st;num<=end;num++){
            boolean prime=true;
            if(num<=1)
                prime=false;
        for (int i=2;i<=Math.sqrt(num);i++){
            if(num%1==0){
                prime=false;
                break;

            }
        }if(prime)
            System.out.println(num);
        else
            System.out.println("not prime");

        }

    }
}