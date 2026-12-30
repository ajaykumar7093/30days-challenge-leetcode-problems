class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer>map=new HashMap<>();
        for(String s1:arr){
            map.put(s1,map.getOrDefault(s1,0)+1);
        }
        int found=0;
        for(String s2:arr){
            if(map.get(s2)==1){
                found++;
                if(k==found){
                    return s2;
                }
            }
        }
        return "";

        
    }
}