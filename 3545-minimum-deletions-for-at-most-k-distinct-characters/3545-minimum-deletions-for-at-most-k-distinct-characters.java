class Solution {
    public int minDeletion(String s, int k) 
    {
     int arr[]=new int[122];
     for(int i=0;i<s.length();i++)
     {
        char c=s.charAt(i);
        int t=(int)c-97;
        arr[t]++;
     }
     Arrays.sort(arr);
     int sum=0;
     for(int i=121;i>121-k;i--)
      sum+=arr[i];
     return s.length()-sum;
    }
}