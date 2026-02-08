// sort an array from n to 1
class Rp2{
    public static void print(int n){
        if (n == 0) {
            return;
        }
        System.out.print(n+" ");
        print(n-1);
    }
    public static void main(String[] args) {
        int n = 10;
        print(n);
    }
}