class Solution {
    public boolean isPalindrome(int x) {

       if(x < 0){
        return false;
       } 

       int check = x;

       int rev = 0;

       while(x != 0){
        
        int digit = x % 10 ;

        rev = rev * 10 + digit;

        x = x / 10;
       }


       if(check == rev){
        return true;
       }

       return false;
    }
}