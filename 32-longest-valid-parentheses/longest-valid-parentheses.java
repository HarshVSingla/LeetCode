class Solution {
    public int longestValidParentheses(String s) {

        // 1st approach: Using two pointer

        // int open = 0;
        // int close= 0;
        // int result =0;
        // int n = s.length();

        // for(int i=0;i<n;i++){

        //     if(s.charAt(i)=='('){
        //         open++;
        //     }
        //     else{
        //         close++;
        //     }

        //     if(open==close){
        //         result = Math.max(result,open+close);
        //     }
        //     else if(close>open){
        //         close = 0;
        //         open =0;
        //     }

        // }

        // open=0;
        // close=0;


        // for(int i = n-1;i>=0;i--){

        //     if(s.charAt(i)=='('){
        //         open++;
        //     }
        //     else{
        //         close++;
        //     }

        //     if(open==close){
        //         result = Math.max(result,open+close);
        //     }

        //     else if(open>close){
        //         open =0;
        //         close =0;
        //     }

        // }

        // return result;


        // 2nd approach: using stack

        Deque<Integer> st = new ArrayDeque<>();

        st.push(-1);

        int ans=0;

        for(int i=0;i<s.length();i++){

            if(s.charAt(i)=='('){
                st.push(i);
            }

            else{

                st.pop();

                if(st.isEmpty()){
                    st.push(i);
                }
                else{
                    ans = Math.max(ans, i-st.peek());
                }

            }

        }

        return ans;
        
    }
}