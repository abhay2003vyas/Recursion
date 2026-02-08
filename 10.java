// Perutauin with Case Change 
class RP10{
    public static void solve(String Ip, String Op){
        if(Ip.length() == 0){
            System.out.println(Op);
            return;
        }
        String Op1 = Op;
        String Op2 = Op;
        Op1 = Op1 + Ip.charAt(0);
        Op2 = Op2 + Character.toUpperCase(Ip.charAt(0));
        Ip = Ip.substring(1);
        solve(Ip, Op1);
        solve(Ip, Op2);
        return;
    }
    public static void main(String[] args) {
        String str = "abc";
        String output = "";
        solve(str, output);

    }
}