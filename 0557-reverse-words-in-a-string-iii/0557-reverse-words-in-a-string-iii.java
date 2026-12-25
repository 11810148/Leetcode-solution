class Solution {
    public String reverseWords(String s) {
        
     String arr[]=s.split("\\s+");
     String ans= Arrays.stream(arr).map(x->new StringBuilder(x).reverse().toString()).collect(Collectors.joining(" "));
     return  ans.strip();


    }
}