class Solution {
    public int reverse(int x) {
        
        int n = -2147483648;
        int p = 2147483647;

        int rev = 0;

        while(x != 0){

            int digit = x % 10;

            x = x / 10; 

            if( rev > 214748364 || (rev == 214748364 && digit > 7)){
                return 0;
            }else if( rev < -214748364 || (rev == -214748364 && digit < -8)){
                return 0 ; 
            }

            rev = rev * 10 + digit ;

        }

        return rev;
    }
}