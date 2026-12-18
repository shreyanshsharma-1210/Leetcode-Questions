class Solution {
    public String simplifyPath(String path) {
        String[] dir = path.split("/");
        Stack<String> st = new Stack<>();
    
        for(String s : dir){
            if(s == "" || s.equals(".")){
                continue;
            }
            else if(s.equals(".."))
                {
                    if(!st.isEmpty()) {
                        st.pop();
                    }   
                }
            else {
                st.push(s);       
            }
            
        }
        if(st.isEmpty()) return "/";
        String ans = new String();
        for(int i = 0; i<st.size(); i++){
            ans = ans +"/"+ st.get(i);
            
        }
        return ans;
    
    }    
}