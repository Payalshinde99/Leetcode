class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> n=new ArrayList<>();
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(Character.isDigit(c))
            {
                int no=Character.getNumericValue(c);
                if(!(n.contains(no)))
                {
                    n.add(no);
                }
            }
        }
        Collections.sort(n);
        if(n.size()>=2)
        {
            return n.get(n.size()-2);
        }
        else
        {
            return -1;
        }
    }
}