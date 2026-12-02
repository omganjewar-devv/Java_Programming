import java.util.*;

class program442
{
    public static void main(String[] args) 
    {
        // non synchronised
        HashMap <Integer,String> hobj = new HashMap <Integer,String> ();

        hobj.put(11,"Apple");
        hobj.put(12,"Apple");      // Duplicate value (no issue)
        hobj.put(13,"Chair");
        hobj.put(14,"Meoww");
        hobj.put(13,"ChairX");      // Duplicate Key   ( issue , it overwrites)

        System.out.println(hobj);
    }    
}
