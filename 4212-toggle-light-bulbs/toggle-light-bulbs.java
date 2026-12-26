class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> hm= new HashMap<>();
        for(int i=0; i<bulbs.size(); i++){
            hm.put(bulbs.get(i), hm.getOrDefault(bulbs.get(i),0)+1);
        }
        ArrayList<Integer> result= new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry: hm.entrySet()){
            if(entry.getValue() % 2 !=0){
                result.add(entry.getKey());
            }
        }
        Collections.sort(result);
        return result;
        
    }
}