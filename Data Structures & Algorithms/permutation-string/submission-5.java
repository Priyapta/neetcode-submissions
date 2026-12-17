// import java.util.HashMap
class Solution {
    public boolean checkInclusion(String s1, String s2) {

    HashMap<Character, Integer> charMap = new HashMap<>();

    for (int i = 0 ; i < s1.length(); i++){
        char c = s1.charAt(i);
        if (!charMap.containsKey(c)){
            charMap.put(c,1);
        }
        else{
            charMap.put(c,charMap.get(c) + 1);
        }
    }
    int leftPointer = 0; 
    int rightPointer = 0 ;
  

    while (rightPointer < s2.length()) {
        Character c = s2.charAt(leftPointer);
        Character c1 = s2.charAt(rightPointer);
        if (!charMap.containsKey(c1)){
            if(charMap.containsKey(c)){
                charMap.put(c,charMap.get(c) + 1);
            }
        }
        if (charMap.containsKey(c1) ){
           
            while(charMap.get(c1) <= 0 && leftPointer < rightPointer){
                c = s2.charAt(leftPointer);
                if(charMap.containsKey(c)){
                    charMap.put(c,charMap.get(c) + 1);
                }
                leftPointer ++;
                

            }
            charMap.put(c1,charMap.get(c1)-1);

            
        
           
        
        }
        if (charMap.values().stream().allMatch(value -> value == 0)){
            return true;
        }
       
        while (!charMap.containsKey(c1) && leftPointer < rightPointer){
           
            // if(charMap.containsKey(s2.charAt(leftPointer)) ){
            //     charMap.put(s2.charAt(leftPointer),charMap.get(s2.charAt(leftPointer)) + 1);

            // }

            leftPointer ++;
            c = s2.charAt(leftPointer);
            if (charMap.containsKey(c)){
                charMap.put(c,charMap.get(c)+1);

            }

        }
       
        rightPointer++;
    



    }
    return false;
        
    }
}
