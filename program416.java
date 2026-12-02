class Student 
{
    public int Rno;
    public String Name;
    public float Marks;
    public String City;
}

class program416 {
    public static void main(String A[]) {
        
        Student sobj = new Student();

        sobj.Rno = 11;
        sobj.Name = "Om";
        sobj.Marks = 95.9f;
        sobj.City = "Pune";

        System.out.println(sobj);
    }
}
