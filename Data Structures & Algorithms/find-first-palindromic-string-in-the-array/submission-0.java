class Solution {
    public String firstPalindrome(String[] words) {
       for(String x:words)
       {
        String reverse = new StringBuilder(x).reverse().toString();
        if (x.equals(reverse))
          return x;
       }
       return "";
    }
}
