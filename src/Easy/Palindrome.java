package Easy;

public class Palindrome {

    public static void main(String[] args) {
        System.out.println(isPalindrome(-121));
    }
    static Boolean isPalindrome(int x){
        int num = x;
        int reverse = 0;
        while (x > 0){
            int rem = x % 10;
            reverse = reverse * 10 + rem;
            x = x / 10;
        }

        if(num == reverse){
            return true;
        }
        return false;
    }
}
