import java.util.*;
public class Main
{
	public static void main(String[] args) {
		System.out.print("enter =");
		Scanner cs = new Scanner(System.in);
		int n = cs.nextInt();
		for(int i =1; i<=10; i++){
		    System.out.println(n +" x "+ i +" = "+ (n*i) );
		}
	}
}
