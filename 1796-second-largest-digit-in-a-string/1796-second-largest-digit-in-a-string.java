class Solution {
    public int secondHighest(String s) {
        //Set<Integer> set= new HashSet<>();
        PriorityQueue<Character> set = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                if(!set.contains(s.charAt(i))){
                set.add(s.charAt(i));
                }
                System.out.println(s.charAt(i));
            }
        }
        if(set.isEmpty() || set.size()==1) return -1;
        int lar= set.poll()-'0';
        System.out.println(lar);
        int sec= set.poll()-'0';
        System.out.println(sec);
        return lar!=sec?sec:-1;
    }
}