// Print Subsets

class Rp8{
    public static void solve(String Ip , String Op){
        if(Ip.length() == 0){
            System.out.println(Op);
            return;
        }
        String Op1 = Op;
        String Op2 = Op;
        Op2 = Op2 + Ip.charAt(0);
        Ip = Ip.substring(1);// skips first index or remove first char
        solve(Ip, Op1);
        solve(Ip, Op2);
        return;
    }
    public static void main(String[] args) {
        String Ip  = "aab";
        String Op = "";
        solve(Ip, Op);
    }
}