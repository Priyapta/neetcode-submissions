class Solution {
    public boolean isValid(String s) {
        int lengthChar = s.length()-1;
        Stack<Character> tumpukan = new Stack();
        if (s.length() % 2 != 0){
            return false;
        }
        for (int i = 0 ; i < s.length(); i++){
            Character current = s.charAt(i);
            
            if (current == '{' || current == '('  || current == '['){
                tumpukan.push(s.charAt(i));

            }
            if (tumpukan.isEmpty()) {
                return false;
            }

            Character charCheck = tumpukan.peek();
            
            if (current == ']'){
                if(charCheck != '['){
                return false;

                }
                tumpukan.pop();
              

            }
            else if (current == ')'){
                if(charCheck != '('){
                    return false;

                }
                tumpukan.pop();

            }
            else if (current == '}'){
                if(charCheck != '{'){
                  return false;

                }
                tumpukan.pop();

            }

          
        }
        if (tumpukan.isEmpty()){
        return true;

        }
        else{
            return false;
        }
    }
  
}
