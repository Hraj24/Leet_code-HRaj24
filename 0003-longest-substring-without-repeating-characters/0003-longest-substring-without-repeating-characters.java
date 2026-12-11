class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int j=0;
        int len=0;
        Set<Character> unique=new HashSet<>();
        for(int i=0;i<n;i++){
            while(!unique.add(s.charAt(i))){
                unique.remove(s.charAt(j));
                j++;
            }
            len=Math.max(len,i-j+1);
        }
        return len;
    }
}