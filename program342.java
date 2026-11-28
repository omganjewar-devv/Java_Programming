import java.util.Scanner;

class program342
{
    public static void main(String A[]) 
    {
        // int Arr[5] = {0};    // not allowed 
        int Arr[] = new int[5];
        
        int iCnt = 0;

        Scanner scanner = new Scanner(System.in);  // system.in means input from keyboard
        
        System.out.println("Enter the elements : ");
        for(iCnt = 0 ; iCnt < (Arr.length) ; iCnt++)    // updated
        {
            Arr[iCnt] = scanner.nextInt();
            
        }

        System.out.println("Elements of Array are : ");
        for(iCnt = 0 ; iCnt < (Arr.length) ; iCnt++)    // updated
        {
            System.out.println(Arr[iCnt]);
            
        }
    }
}
