class Solution {
    public boolean isPalindrome(int x) {
        int n=x;
        int pldrme=0;
        while(n>0){
            pldrme=pldrme*10+(n%10);
            n/=10;
        }
        if(x<0){
            return false;
        }else if(x==pldrme){
            return true;
        }
        return false;
    }
}