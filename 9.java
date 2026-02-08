// Permutation with Spaces 

class Rp9{
    public static void solve(String Ip, String Op){
        if(Ip.length() == 0){
            System.out.println(Op);
            return;
        }
        String Op1 = Op;
        String Op2 = Op;
        Op1 = Op1 + "_";
        Op1 = Op1 + Ip.charAt(0);
        Op2 = Op2 + Ip.charAt(0);
        Ip = Ip.substring(1);
        solve(Ip, Op1);
        solve(Ip, Op2);
        return;
    }
    public static void main(String[] args) {
        String s = "abc";
        String ans = "";
        ans += s.charAt(0);
        s = s.substring(1);
        //System.out.println(s);
        solve(s, ans);
    }
}