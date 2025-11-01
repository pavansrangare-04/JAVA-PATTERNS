import java.util.*;
public class Loop {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
      System.out.println("ENTER A NUMBER:");
        int n = sc.nextInt();

        System.out.println("ENTER NUMBER upto"+ n+";");
for (int i=2;i<=n;i+=2){
System.out.println(i+"");
}
    }
}