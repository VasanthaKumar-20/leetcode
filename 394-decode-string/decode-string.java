class Solution {
    public String decodeString(String s) {
        Stack<Character> stack = new Stack<>();
        String ans="";
        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            if(Character.isLetter(ch) && !stack.contains('['))
            {
                ans+=ch;
            }
            else if(ch!=']')
            {
                stack.push(ch);
            }
            else
            {
                String a="";
                while(stack.peek()!='[')
                {
                    a=stack.pop()+a;
                }
                stack.pop();
                String b="";
                while(!stack.isEmpty() && Character.isDigit(stack.peek()))
                {
                    b=stack.pop()+b;
                }
                int num=Integer.parseInt(b);
                String c="";
                for(int j=0;j<num;j++)
                {
                    c+=a;                       
                }
                if(stack.contains('['))
                {
                    for(int j=0;j<c.length();j++)
                    {
                        stack.push(c.charAt(j));
                    }
                }
                else
                {
                    ans+=c;
                }
            }
        }
        String c="";
        while(!stack.isEmpty())
        {
            c=stack.pop()+c;
        }
        return ans+c;
    }
}