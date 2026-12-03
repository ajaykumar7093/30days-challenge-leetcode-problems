class Solution {
    public int[] diStringMatch(String s) {
        int n=s.length();
        int left=0;
        int right=n;
        int arr[]=new int[n+1];
       for(int i=0;i<n;i++){
        if(s.charAt(i)=='I'){
            arr[i]=left++;
        }
        else{
            arr[i]=right--;
        }
       }
       arr[n]=left;
       return arr;
        
    }
}