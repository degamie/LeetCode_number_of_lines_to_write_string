class Solution {//New Approach#1 
  //T(C(N)) and S(C(N))==O(N) as it requires contigous space alloc iteratively
    public int[] numberOfLines(int[] widths, String s) {//numberOfLines method declare
        int sum=0;//initilizing Sum
        int line=1;//line's Declare
       for(char c:s.toCharArray())//Char's Iteration
       {
        int i=widths[c-'a'];//widths's indx Val declare
        sum+=i;//Incr Sum
        if(sum>100)//Checking Sum >100th Line
        {
            line++;//incr Lines
            sum=widths[c-'a'];//Width's Sum Calc
        }
       }
       int Output[]=new int[2];//Output arr Decalre
       Output[0]=line;//Output's Initial Line Declare
       Output[1]=sum;//Output's  Line's Sum  Declare
       return Output;//Printing  Output
    }
}
//Old Approach
// class Solution {
//     public int[] numberOfLines(int[] widths, String s) {
//         ArrrayList<Integer> out=new Arrraylist<>();
//         for(int i=0;i<widths.Length;i++){
//            for(int j=0;j<s[i].Length;j++){
//             if(widths[i]==s[j]){
//                 out[i]=Math.max(s[i],s[i+(n-1)]+1);}
//                 else out=0;
//         }
//         }return out;
//     }
// }
