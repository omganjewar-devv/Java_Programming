import java.util.Scanner;

class program341
{
    public static void main(String A[]) 
    {
        int Arr[5] = {0};    // not allowed 
        int iCnt = 0;

        Scanner scanner = new Scanner(System.in);  // system.in means input from keyboard
        
        System.out.println("Enter the elements : ");

        for(iCnt = 0 ; iCnt < (Arr.length) ; iCnt++)    // updated
        {
            System.out.println(Arr[iCnt]);
            
        }
    }
}
