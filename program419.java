import java.util.*;

class Student 
{
    public int Rno;
    public String Name;
    public float Marks;
    public String City;

    public Student(int A , String B , float C , String D)
    {

        this.Rno = Rno;
        this.Name = Name;
        this.Marks = Marks;
        this.City = City;
    }
    public String toString()
    {
        return Rno + " | "+Name+" | "+Marks+" | "+City;
    } 
}

class program419 {
    public static void main(String A[]) {
        
        Student sobj1 = new Student(11,"Amit",89.78,"Pune");
        Student sobj2 = new Student(12,"Yash",88.46,"Pune");
        Student sobj3 = new Student(13,"gauri",92.08,"Pune");
        Student sobj4 = new Student(14,"pooja",99.78,"Pune");

        System.out.println(sobj1);
        System.out.println(sobj2);
        System.out.println(sobj3);
        System.out.println(sobj4);
        
    }
}
