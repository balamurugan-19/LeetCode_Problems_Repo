class Solution {
    public int distributeCandies(int[] candyType) {
    HashSet<Integer>h =new HashSet<>();
    for(int i=0;i<candyType.length;i++){
        h.add(candyType[i]);
    }
    int b=h.size();
    int t=candyType.length/2;
     int min =Math.min(b,t);
    return min;
    }

}