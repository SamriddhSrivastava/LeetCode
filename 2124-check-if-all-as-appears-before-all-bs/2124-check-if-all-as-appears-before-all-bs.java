class Solution {
    public boolean checkString(String s) 
    {
        int t=0;
      for(int i=0;i<s.length();i++)
      {
        char c=s.charAt(i);
        if(t==1 && c=='a')
        return false;
        if(c=='b')
            t=1;
      }   
      return true;
    }
}