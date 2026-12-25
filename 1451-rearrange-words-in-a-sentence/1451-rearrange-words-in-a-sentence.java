class Solution {
    public String arrangeWords(String text) {
    String arr[]=text.split("\\s+");
        
   String ans= Arrays.stream(arr).sorted(Comparator.comparing(String::length)).collect(Collectors.joining(" "));
   return  ans.strip().substring(0,1).toUpperCase()+ans.substring(1,ans.length()).toLowerCase();

    }
}