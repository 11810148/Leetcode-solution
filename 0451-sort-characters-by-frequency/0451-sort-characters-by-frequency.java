class Solution {
    public String frequencySort(String s) {
        Map<Character,Long>map=s.chars().mapToObj(x->(char)x).collect(Collectors.groupingBy(x->x,Collectors.counting()));
       ///t-1,r-1,e-2
     return map.entrySet().stream().sorted(Map.Entry.<Character,Long>comparingByValue().reversed()).map(x->String.valueOf(x.getKey()).repeat((int)(long)x.getValue())).collect(Collectors.joining());

    }
}