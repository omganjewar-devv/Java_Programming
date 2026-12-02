import java.util.*;

class program441
{
    public static void main(String[] args) 
    {
        // non synchronised
        HashMap <Integer,String> hobj = new HashMap <Integer,String> ();

        hobj.put(11,"Apple");
        hobj.put(12,"Sagar");
        hobj.put(13,"Chair");
        hobj.put(14,"Meoww");
        hobj.put(13,"Chair");      // Duplicate Key

        System.out.println(hobj);
    }    
}
