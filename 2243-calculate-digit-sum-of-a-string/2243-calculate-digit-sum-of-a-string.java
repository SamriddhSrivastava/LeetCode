class Solution {
    public String digitSum(String s, int k) 
    {
      while(s.length()>k)
      {
           int sum=0;
           String s1="";
          for(int i=0;i<s.length();i++)
          {
            sum+=s.charAt(i)-'0';
            if((i+1)%k==0 || i==s.length()-1)
            {
              s1+=sum;
              sum=0;
            }
          }
          s=s1;
      }
      return s;
    }
}