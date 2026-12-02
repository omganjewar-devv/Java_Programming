import java.util.*;

class program447
{
    public static void main(String[] args) 
    {
     
        HashMap <Integer,String> hobj = new HashMap <Integer,String> ();

        hobj.put(11,"Amit");
        hobj.put(12,"Sagar");      
        hobj.put(13,"Rohit");
        hobj.put(14,"Puja");

        System.out.println(hobj);

        Set keys = hobj.keySet();


        System.out.println(hobj.containsKey(12));
        System.out.println(hobj.containsValue("Sagar"));
    }    
}
