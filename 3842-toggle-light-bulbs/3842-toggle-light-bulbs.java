class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> ans = new ArrayList<>();
        
        for(int bulb : bulbs)
        {
            if(ans.contains(bulb))
            {
                ans.remove(Integer.valueOf(bulb));
            }
            else
            {
                ans.add(bulb);
            }
        }
        
        Collections.sort(ans);
        
        return ans;
    }
}


// ArrayList<Integer> numbers = new ArrayList<>(List.of(10, 20, 30));
// numbers.remove(1);                  // Removes index 1 (value 20)
// numbers.remove(Integer.valueOf(10)); // Removes value 10
