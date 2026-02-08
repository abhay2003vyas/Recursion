// Reverse a stack without using extra space

import java.util.*;
class Rp5{
    public static void reverse(Stack<Integer>s){
        if(s.size() == 1){
            return;
        }
        int temp = s.peek();
        s.pop();
        reverse(s);
        insert(s, temp);
        return;
        
    }
    public static void insert(Stack<Integer>s,int temp){
        if(s.isEmpty()){
            s.push(temp);
            return;
        }
        int Temp = s.peek();
        s.pop();
        insert(s, temp);
        s.push(Temp);
        return;
        
    }
    public static void main(String[] args) {
        int []arr = {1,2,3,4,5};
        Stack<Integer> s = new Stack<>();
        for (int num : arr) {
            s.push(num);
        }
        System.out.println("Before Reversing");
        System.out.println(s);
        System.out.println("After Reversing");
        int k = s.size() / 2 + 1;
        if(s.isEmpty()){
            System.out.println(-1);
        }
        reverse(s);
        System.out.println(s);
    }
}