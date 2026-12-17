class Solution {
    public boolean isValid(String s) {

    if(s.length()%2!=0){
        return false;
    }

    Deque<Character> ans = new ArrayDeque<>();

    // for(int i=0;i<s.length();i++){
    //     if(s.charAt(i)=='(' || s.charAt(i)=='[' ||s.charAt(i)=='{'){
    //         ans.push(s.charAt(i));
    //     }

        
    //     else if(s.charAt(i)==')'){
    //         if(ans.isEmpty()){
    //             return false;
    //         }
    //         else{
    //             if(ans.pop()!='('){
    //                 return false;
    //             }
    //         }
    //     }

    //     else if(s.charAt(i)=='}'){
    //         if(ans.isEmpty()){
    //             return false;
    //         }
    //         else{
    //             if(ans.pop()!='{'){
    //                 return false;
    //             }
    //         }
    //     }

    //     else{
    //         if(ans.isEmpty()){
    //             return false;
    //         }

    //         else{
    //             if(ans.pop()!='['){
    //                 return false;
    //             }
    //         }
    //     }


    // }  

    // if(ans.size()!=0){
    //     return false;
    // }
    // else{
    //     return true;
    // }      
        

    // SMALLER APPOACH:

    for(int i=0;i<s.length();i++){

        char ch = s.charAt(i);

        if(ch=='('){
            ans.push(')');
        }

        else if(ch=='['){
            ans.push(']');
        }

        else if(ch=='{'){
            ans.push('}');
        }

        else if(ans.isEmpty() || ans.pop()!=ch){
            return false;
        }
    }

    return ans.isEmpty();

    }
}