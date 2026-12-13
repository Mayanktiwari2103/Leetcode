class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='a' && s.charAt(i)<='z'){
                sb.append(s.charAt(i));
            }
            else{
                int ch=(int)s.charAt(i-1)+(s.charAt(i)-'0');
                sb.append((char)ch);
            }
        }

        return sb.toString();
    }
}