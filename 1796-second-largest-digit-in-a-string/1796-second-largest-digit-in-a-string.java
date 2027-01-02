class Solution {
    public int secondHighest(String s) {
        int[] num=new int[10];
        for(int i=0;i<s.length();i++)
        {
            if(Character.isDigit(s.charAt(i))){
                num[s.charAt(i)-'0']=1;
            }
        }
        int lar=-1;
        int sec=-1;
        for(int i=0;i<num.length;i++){
            if(num[i]==1){
                sec=lar;
                lar=i;
            }
        }
        return sec;
    }
}