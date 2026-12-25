class Solution {
    public String reverseWords(String s) {
        
   
      return Arrays.stream(s.split("\\s+")).map(x->new StringBuilder(x).reverse().toString()).collect(Collectors.joining(" ")).strip();
    


    }
}