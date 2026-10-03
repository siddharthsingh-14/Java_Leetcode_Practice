class Solution796 {
    public boolean rotateString(String s, String goal) {
    
        if(s.length()!=goal.length()) return  false;
        int  n = s.length();

        StringBuilder sb1 = new StringBuilder();
        for(int  i =0; i<n;i++){
            sb1.append(s.charAt(i));
        }

        for(int i = 0 ; i<n; i++){
            char  first = sb1.charAt(0);
            sb1.deleteCharAt(0);
            sb1.append(first);
            if(sb1.toString().equals(goal)) return true;
        }

        
        return  false;
    }
}