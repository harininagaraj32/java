class stringp{
public static void printp(string str,string result)
{
if(str.length()==0)
{
system.out.println(result+" " );
return;
}
for(int i=0;i<str.length();i++)
{
char ch=str.charAt(i);
string X=str.substring(0,i)+str.substring(i+1);
printp(result,X);
}
}
public static void main(string args[])
{
string s="abc";
printp(s," ");
}
}
