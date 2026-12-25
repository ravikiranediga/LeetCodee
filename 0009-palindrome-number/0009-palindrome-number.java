class Solution {
    public boolean isPalindrome(int x) {
        int num =x;
        int original = num;
        int rev=0;

        while (num>0){
            int digit = num % 10;
            rev =rev * 10 + digit;
            num =num/10;
        }
        if ( original == rev){
            return true;
        }
        else{
            return false;
        }
        }

        
    }