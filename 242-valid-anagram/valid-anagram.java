class Solution {
    public boolean isAnagram(String s, String t) {

        // 1st approach:

        // HashMap<Character,Integer> map = new HashMap<>();
        int n = s.length();
        int m = t.length();

        // for(int i=0;i<n;i++){
        //     map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        // }

        // for(int i=0;i<m;i++){

        //     if(!map.containsKey(t.charAt(i))){
        //         return false;
        //     }

        //     else{
        //         map.put(t.charAt(i),map.get(t.charAt(i))-1);
        //         if(map.get(t.charAt(i))==0){
        //             map.remove(t.charAt(i));
        //         }
        //     }

        // }

        // if(map.size()!=0){
        //     return false;
        // }
        // else{
        //     return true;
        // }



        // 2nd approach : Using fixed size array:

        int[] arr = new int[26];

        for(int i=0;i<n;i++){
            arr[s.charAt(i)-'a']++;
        }

        for(int i=0;i<m;i++){
            arr[t.charAt(i)-'a']--;
        }

        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                return false;
            }
        }

        return true;
    }
}