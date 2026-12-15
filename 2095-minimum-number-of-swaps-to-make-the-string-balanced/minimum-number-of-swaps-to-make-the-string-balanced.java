class Solution {
    public int minSwaps(String s) {
        
        if(s.length()==0){
            return 0;
        }

        int n = s.length();
        int close =0;
        int open = 0;

        for(int i=0;i<n;i++){
            char ch = s.charAt(i);

            if(ch=='['){
                open++;
            }
            else{

                if(open>0){
                    open--;
                }
                else{
                    close++;
                }
            }
        }

        return (open+1)/2 ;
        
    }
}