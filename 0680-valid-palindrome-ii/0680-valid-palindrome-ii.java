class Solution {
    public boolean validPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while(left < right){
            if(s.charAt(left) != s.charAt(right)){
                return CheckPalindrom(s, left + 1, right) || CheckPalindrom(s, left, right - 1);
            }
            left++;
            right--;
        }
        return true;
    }

    public boolean CheckPalindrom(String s, int left, int right){
        while(left < right){
            if(s.charAt(left) != s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}