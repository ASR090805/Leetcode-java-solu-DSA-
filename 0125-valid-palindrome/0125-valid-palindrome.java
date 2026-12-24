class Solution {
    public boolean isPalindrome(String s) {
        if(s==null ) return true;
        int i=0,j=s.length()-1;
        s=s.toLowerCase();
        while(i<j){
            while(!Character.isLetterOrDigit(s.charAt(i))){
                i++;
                if(i==s.length()) return true;
            }
            while(!Character.isLetterOrDigit(s.charAt(j)) && j>=0){
                j--;
                if(j==-1) return true;
            }
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}