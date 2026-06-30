import java.util.*;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a num:- ");
        int ip = sc.nextInt();
        String s = "";
        while(ip > 0){
            s = ip%10+ s;
            ip=ip/10;
        }
        System.out.println(s);
    }
}