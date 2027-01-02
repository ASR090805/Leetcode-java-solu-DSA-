class Solution {
    public int secondHighest(String s) {
        int lar=-1,sec=-1;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='a' && s.charAt(i)<='z') continue;
            int dig=s.charAt(i)-'0';
            if(dig>lar) {
                sec=lar;
                lar=dig;
            }
            else if(lar>dig && dig>sec){
                sec=dig;
            }
        }
        return sec;
    }
}