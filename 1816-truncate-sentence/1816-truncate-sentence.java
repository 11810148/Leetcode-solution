class Solution {
    public String truncateSentence(String s, int k) {
        String ans="";
    String arr[]=s.split("\\s+");
    for(int i=0;i<k;i++){
       ans+=arr[i];
       ans+=" ";
    }

   return ans.stripTrailing();

    }
}