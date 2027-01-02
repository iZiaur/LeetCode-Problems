class Solution {
    public int secondHighest(String s) {
        int firstlargest=-1;
        int secondlargest=-1;
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int x=s.charAt(i)-'0';
                if(x>firstlargest){
                    secondlargest=firstlargest;
                    firstlargest=x;
                }else if(x>secondlargest && x<firstlargest){
                    secondlargest=x;
                }
            }
        }
        return secondlargest;
    }
}