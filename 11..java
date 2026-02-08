
// Letter case change permutation
class Rp11{
    public static void solve(String Ip, String Op){
        if(Ip.length() == 0){
            System.out.println(Op);
            return;
        }
        
        if(Character.isLetter(Ip.charAt(0))){
            char c = Ip.charAt(0);
            String Op1 = Op;
            String Op2  = Op;
            Op1 = Op1 + Character.toUpperCase(c);
            Op2 = Op2 + Character.toLowerCase(c);
            Ip = Ip.substring(1);
            solve(Ip, Op1);
            solve(Ip, Op2);
        }
        else{
            char c = Ip.charAt(0);
            Op = Op + c;
            Ip = Ip.substring(1);
            solve(Ip,Op);   
        }
        return;
    }
    public static void main(String[] args) {
        String str = "a1B2";
        String Op = "";
        solve(str, Op);
    }
}