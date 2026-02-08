//Tower of Hanoi | Recursion

import java.util.Scanner;


class Rp7{
    public static void solve(String s,String d,String h,int n){
        if(n == 1){
            System.out.println("Moving plate "+n+" from "+s+" to "+d );
            return;
        }
        solve(s, h, d, n-1);
        System.out.println("Moving plate "+n+" from "+s+" to "+d );
        solve(h, d, s, n-1);
        return;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter No of Desks :");
        int n = sc.nextInt();
        String s = "source";
        String h = "helper";
        String d = "destination";
        solve(s, d, h, n);
    }
}