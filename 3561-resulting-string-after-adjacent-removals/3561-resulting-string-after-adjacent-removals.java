class Solution {
    public String resultingString(String s) {
        Stack<Character> s1 = new Stack<>();
        
        for(int i = 0; i<s.length(); i++){
            char ch = s.charAt(i);
            // System.out.println(s1);
            // System.out.println(ch);
            if(s1.isEmpty())
            {
                s1.push(ch);
            }
                      
            else if(Math.abs(s1.peek() - ch) == 1 ||Math.abs(s1.peek() - ch) == 25)
            {
                s1.pop();
            }
            else
            {
                s1.push(ch);
            }
        }
        
        StringBuilder str = new StringBuilder();
        for(char ch : s1){
            str.append(ch);
        }

        return str.toString();
    }
}