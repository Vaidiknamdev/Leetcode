class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        if(map.size()<=k){
            return 0;
        }

        List<Integer> freq = new ArrayList<>(map.values());
        int deletion = 0;
        int distinct = map.size();
        Collections.sort(freq);

        for(int ele:freq){
            if(distinct<=k){
                break;
            }
            deletion += ele;
            distinct--;
        }
        return deletion;

    }
}