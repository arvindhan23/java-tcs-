import java.util.Scanner;
public class exs{
public static void main(String[]args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter number: ");
int n = sc.nextInt();
for(int i = 0; i<= n; n++)
{
if(n%i == 0)
System.out.println("Not a prime");
else
System.out.println("Is a prime");
}
}
}