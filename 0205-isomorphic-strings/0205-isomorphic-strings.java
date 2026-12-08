class Solution {
    public boolean isIsomorphic(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        int[] maps = new int[256];
        int[] mapt = new int[256];

        for(int i=0 ; i<s.length(); i++){
            char s1 = s.charAt(i);
            char t1 = t.charAt(i);

            if(maps[s1] != mapt[t1]){
                return false;
            }

            maps[s1] = i+1;
            mapt[t1] = i+1;

        }
   
return true ; 
   
}
}