/*wap to input marks from and user and print whether he is
 fail or pass using ternary operators*/
import java.util.*;
public class p10 {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your marks");
        Double marks = sc.nextDouble();
        String result=(marks>=33)? "Pass":"Fail";
        System.out.println(result);


    }
}
