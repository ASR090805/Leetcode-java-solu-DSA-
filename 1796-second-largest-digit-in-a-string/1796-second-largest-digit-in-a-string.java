class Solution {
    public int secondHighest(String s) {
        PriorityQueue<Character> set = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                if(!set.contains(s.charAt(i))){
                set.add(s.charAt(i));
                }
            }
        }
        if(set.isEmpty() || set.size()==1) return -1;
        int lar= set.poll()-'0';
        int sec= set.poll()-'0';
        return lar!=sec?sec:-1;
    }
}