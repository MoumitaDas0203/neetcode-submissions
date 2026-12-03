class Solution {
    public boolean isPalindrome(String s) {
    
        int i=0, j=s.length()-1;
        while( i < j ){
            if (!isAlphaNumeric(s.charAt(i))){
                i++;
            } else
            if (!isAlphaNumeric(s.charAt(j))){
                j--;
            } else
            if ((Character.toLowerCase(s.charAt(i)) == Character.toLowerCase(s.charAt(j))) ){
                i++;
                j--;
            } 
            else{
                return false;
            }
        }
        return true;
    }

    public boolean isAlphaNumeric(Character c){
        if ( (c >= 65 && c <= 90) || (c >= 97 && c <= 122) || (c >= 48 && c <= 57) ){
            return true;
        }
        return false;
    }
}
