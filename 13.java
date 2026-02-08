import java.util.*;
class Rp13 {
    public static void main(String[] args) {
        System.out.println(NBitBinary(3));
        System.out.println("abhay vyas");
    }
    public static void solve(int ones,int zeros,String Op ,int N, List<String>list){
        if(N == 0){
            list.add(Op);
            return;
        }
        String Op1 = Op;
            Op1 += "1";
            solve(ones+1,zeros,Op1,N-1,list);
        if(ones> zeros){
            String Op2 = Op;
            Op2 += "0";
            solve(ones,zeros+1,Op2,N-1,list);
        }
        return;
    }
    public static ArrayList<String> NBitBinary(int N) {
        
        ArrayList<String>list = new ArrayList<>();
        int ones  = 0;
        int zeros = 0;
        String Op = "";
        solve(ones,zeros,Op,N,list);
        return list;
    }
}