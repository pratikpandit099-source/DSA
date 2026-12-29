class Solution {
    public void reverseString(char[] s) {
        int l=0;
        int r = s.length-1;
        swap(s,l,r);
        
       
            }
            public void  swap(char[] s,int i,int j){
                if(i>=j) return;
                char temp = s[i];
                s[i]= s[j];
                s[j] = temp;
                
                    swap(s,i+1,j-1);
            }

}