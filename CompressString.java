class CompressString{

    public static void main(String[] args) {
        String s = "aabbaccdda";
        int count = 1;
        String ans = ""; 
        for(int i=1; i<=s.length(); i++){
            if(i<s.length() && s.charAt(i) == s.charAt(i-1) ){
                count++;
            }
            else{
                ans = ans + s.charAt(i-1) + count;
                count =1; 
            }
        }
        System.out.println(ans);
    }
}