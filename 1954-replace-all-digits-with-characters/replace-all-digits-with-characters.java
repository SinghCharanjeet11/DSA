class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb= new StringBuilder();
        int n= s.length();
        for(int i=0; i<n; i++){
            if(Character.isDigit(s.charAt(i))){
                int num= s.charAt(i)-'0';
                char ch= (char)(s.charAt(i - 1) + num);
                sb.append(ch);
            }
            else{
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
        
    }
}