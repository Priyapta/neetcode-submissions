

class Solution {
    public boolean isValid(String s) {
        if (s.length() % 2 != 0) {
            return false;
        }

        Stack<Character> tumpukan = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);

            if (current == '(') {
                tumpukan.push(')');
            }
            else if (current == '[') {
                tumpukan.push(']');
            }
            else if (current == '{') {
                tumpukan.push('}');
            }
            else if (tumpukan.isEmpty() || tumpukan.pop() != current) {
                return false;
            }
        }

        return tumpukan.isEmpty();
    }
}