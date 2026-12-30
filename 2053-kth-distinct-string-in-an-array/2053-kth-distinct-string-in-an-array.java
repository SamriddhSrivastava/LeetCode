class Solution {
    public String kthDistinct(String[] arr, int k) 
    {
      int l=0;
      for(int i=0;i<arr.length;i++)
      { int t=0;
        for(int j=0;j<arr.length;j++)
        {
          
          if(i!=j && arr[i].equals(arr[j]))
          {
            t=1;
            break;
          }
        }
        if(t==0)
        l++;
        if(l==k)
        return arr[i];
      }   
      return "";
    }
}