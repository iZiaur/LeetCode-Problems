class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> arr=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            if(arr.contains(bulbs.get(i))){
                arr.remove(bulbs.get(i));
            }else{
                arr.add(bulbs.get(i));
            }
        }
        Collections.sort(arr);
        return arr;
    }
}