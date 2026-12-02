class Student 
{
    public int Rno;
    public String Name;
    public float Marks;
    public String City;

    public String toString()
    {
        return Rno + " | "+Name+" | "+Marks+" | "+City;
    }
}

class program418 {
    public static void main(String A[]) {
        
        Student sobj = new Student();

        sobj.Rno = 11;
        sobj.Name = "Om";
        sobj.Marks = 95.9f;
        sobj.City = "Pune";

        System.out.println(sobj);  // implicte call to toString
    }
}
