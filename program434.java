import java.util.*;

class program434
{
    public static void main(String[] args) 
    {
        HashSet <Integer> hobj = new HashSet <Integer> ();

        hobj.add(11);
        hobj.add(21);
        hobj.add(51);
        hobj.add(101);
        hobj.add(51);        // will not be added , as Hashset dont considers duplicate values.

        System.out.println(hobj);    
    }    
}
