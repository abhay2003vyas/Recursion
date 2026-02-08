// Balanced parenthesis
import java.util.*;
class Rp12 {

    public static void solve(int open,int close,String output, List<String>list){
        if(open == 0 && close == 0){
            list.add(output);
            return;
        }
        if(open != 0){
            String Op = output;
            Op += "(";
            solve(open-1,close,Op,list);
        }
        if(close > open){
            String Op = output;
            Op += ")";
            solve(open,close-1,Op,list);
        }
        return;

    }

    public List<String> generateParenthesis(int n) {
        ArrayList<String>list = new ArrayList<>();
        int open = n;
        int close = n;
        String output = "";
        solve(open,close,output,list);
        return list;
    }
}