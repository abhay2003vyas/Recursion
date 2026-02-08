// Delete Mid element from a stack

import java.util.*;
class Rp4{
    public static void solve(Stack<Integer>s,int k){
        if(k == 1){
            s.pop();
            return;
        }
        int temp = s.peek();
        s.pop();
        solve(s, k-1);
        s.push(temp);
    }
    public static void main(String[] args) {
        int []arr = {1,2,3,4,5};
        Stack<Integer> s = new Stack<>();
        for (int num : arr) {
            s.push(num);
        }
        System.out.println("Before Removing");
        System.out.println(s);
        System.out.println("After Removing");
        int k = s.size() / 2 + 1;
        if(s.isEmpty()){
            System.out.println(-1);
        }
        solve(s, k);
        System.out.println(s);
    }
}