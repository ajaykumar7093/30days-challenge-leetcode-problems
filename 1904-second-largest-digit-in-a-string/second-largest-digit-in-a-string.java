class Solution {
    public int secondHighest(String s) {
        Set<Integer>set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
                set.add(Character.getNumericValue(c));
            }
        }
        List<Integer>list=new ArrayList<>(set);
        Collections.sort(list);
        if(list.size()<2){
            return -1;
        }
        int res=list.get(list.size()-2);
        return res; 
    }
}