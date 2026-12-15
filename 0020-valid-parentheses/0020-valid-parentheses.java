class Solution {
    public boolean isValid(String s) {
        Stack<Character> s1 = new Stack<>();
        s1.push(s.charAt(0));
        for(int i =1;i<s.length();i++)
        {
            if(s1.isEmpty())
            {
                s1.push(s.charAt(i));
            }
            else if(s1.peek() == '(' && s.charAt(i) == ')' )
            {
                s1.pop();
            }
            else if(s1.peek() == '{' && s.charAt(i) == '}')
            {
                s1.pop();
            }
            else if(s1.peek() == '[' && s.charAt(i) == ']')
            {
                s1.pop();
            }
            else
            {
                s1.push(s.charAt(i));
            }
        }
        
        return s1.isEmpty();
    }
}