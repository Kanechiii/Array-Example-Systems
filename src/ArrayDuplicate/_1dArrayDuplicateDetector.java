package ArrayDuplicate;
import java.util.*; 
import javax.swing.*;

public class _1dArrayDuplicateDetector {
    
    static Scanner in = new Scanner(System.in); 
    static int size;
    static int arr[];
    
    public static void main(String[] args) 
        {
            String input; 

            do {

                GetInput();
                Computation();
                
                do{
                    System.out.print("\nTry again? Please enter an input [y/n]: ");
                    input = in.next();
                    if(!input.equals("y") && !input.equals("n"))
                        {
                            JOptionPane.showMessageDialog(null, "Invalid input! Please try again", "ERROR: INPUT INVALID", JOptionPane.ERROR_MESSAGE);
                        }
                    }while(!input.equals("y") && !input.equals("n"));
                
                }while(input.equals("y"));
        }
            
    public static void GetInput() 
        {
            String get = JOptionPane.showInputDialog("Enter the size of an array: ");
            size = Integer.parseInt(get);
            System.out.println("Size of an array: " + size);

            arr = new int[size]; 

            System.out.println();

            for(int x=0; x<arr.length; x++)
                {
                    System.out.print("Enter element of INDEX[" + x + "]: ");
                    arr[x] = in.nextInt(); 
                }

            System.out.print("\nThe elements are: ");
            for(int x=0; x<arr.length; x++)
                {
                    System.out.print(arr[x]);
                    if(x < arr.length - 2)
                        {
                            System.out.print(", ");
                        }
                    else if(x == arr.length - 2)
                        {
                            System.out.print(" and ");
                        }
                }
            System.out.println();
        }

    public static void Computation() 
        {
            System.out.println("\n==================================================================");
            System.out.println("RESULT OF INPUT: ");
            boolean counted[] = new boolean[size]; // only used in case there will be no duplicated elements entered by user
            boolean duplicate = false; 

            for(int x=0; x<arr.length; x++)
                {
                    if(counted[x])
                        {
                            continue; //we put continue to skip the counted elements 
                        }

                    int count = 1; // initialization value of counting the duplicated elements, 1 because we are looking for its same element to be called duplicate  
                    String position = " INDEX[" + x + "]"; // initializes string position in checking each index

                    for(int i=x+1; i<arr.length; i++)
                        {    
                            if(arr[x]==arr[i])
                                { 
                                    counted[i]= true; 
                                    count ++; // this control the times how many elements got duplicated within the array 
                                    position += " INDEX[" + i + "]"; // (+=) is for adding one another index position when duplicated element is found 
                                }
                        }
                    if(count > 1)
                        {
                            System.out.println("==================================================================");
                            duplicate = true; 
                            System.out.println("The ELEMENT " + arr[x] + " is duplicated: " + count + " TIMES at" + position);
                        }
                }
                if(!duplicate)
                    {
                        System.out.println("==================================================================");
                        System.out.println("There are NO elements duplicated in this array!");
                    }
                System.out.println("==================================================================");
        } 
    
}
