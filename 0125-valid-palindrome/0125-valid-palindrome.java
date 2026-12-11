class Solution {
    public boolean isPalindrome(String s) {
    String clean = s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
    int left = 0;
    int right = clean.length() - 1;
    while(left<right){
        if(clean.charAt(right) != clean.charAt(left)){
            return false;
        }
        left++; 
        right--; 

}
  return true;
       
  
}

}