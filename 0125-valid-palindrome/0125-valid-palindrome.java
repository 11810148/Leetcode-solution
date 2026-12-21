class Solution {
    public boolean isPalindrome(String s) {
        String str=s.replaceAll("[^A-Za-z0-9]","").toLowerCase();
        if(str.length()==0)return true;
        else{
         for(int i=0,j=str.length()-1;i<j;i++,j--){
            if(str.charAt(i)!=str.charAt(j)){
                return false;
            }
            else{
                continue;
            }


         }

          return true;



        }




    }
}