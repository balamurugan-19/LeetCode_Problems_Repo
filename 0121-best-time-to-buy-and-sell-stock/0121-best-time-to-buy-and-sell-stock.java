class Solution {
    public int maxProfit(int[] prices) {
       int a=prices[0];
       int b=prices[0];
       int m=0;
       int ans=0;
       for(int i=1;i<=prices.length-1;i++){
        if(prices[i]<a){
            a=prices[i];}
            
      else if(prices[i]-a>ans){
                ans=prices[i]-a;}
        } 
     
     if(ans>0){
     return ans;}
     else{return 0;}
    }
}