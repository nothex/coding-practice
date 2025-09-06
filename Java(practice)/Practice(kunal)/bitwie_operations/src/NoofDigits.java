public class NoofDigits {
    public static void main(String[] args) {
        System.out.println(Number_of_digits_in_binary(10,2));
    }
    public static int Number_of_digits_in_binary(int n,int base){
        return (int)(Math.log(n)/Math.log(base))+1;
    }
}
