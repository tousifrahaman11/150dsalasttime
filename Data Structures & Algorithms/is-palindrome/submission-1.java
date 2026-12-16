class Solution {
    public boolean isPalindrome(String s) {
        int l = 0, r = s.length()-1;
        while(l<r){
            while(l < r && !rev(s.charAt(l))){
                l++;
            }
            while(r>l && !rev(s.charAt(r))){
                r--;
            }
            if(Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))){
                return false;
            }
            l++; r--;
        }
        return true;
    }
    boolean rev(char c){
        return (c >= 'A' && c <= 'Z' || c>='a' && c<= 'z' || c >= '0' && c <='9');
    }
}
