class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> tumpukan = new Stack<>();
        for (int i = 0 ; i < tokens.length;i++){
           
            if(tokens[i].equals("+") || tokens[i].equals("-") ||tokens[i].equals("*") ||tokens[i].equals("/") ) {
                int right = tumpukan.pop();
                int left = tumpukan.pop();
                int result = 0 ;
                switch (tokens[i]) {
                case "+":
                    result = left + right;
                    break;
                case "-":
                    result = left - right;
                    break;
                case "*":
                    result = left * right;
                    break;
                case "/":
                    result = left / right;
                    break;
                }
                tumpukan.push(result);

                
            }
            else{
                tumpukan.push(Integer.parseInt(tokens[i]));
            }
        
        }
    return tumpukan.peek();
    }
}
