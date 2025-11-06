package ArrayElement;
import java.util.*; 
import javax.swing.*;

public class HighestLowestElement {
    
    static Scanner in = new Scanner(System.in); 
    static int arr[]; 
    static int size; 
    static int highElement, lowElement; 
    static int highIndex, lowIndex;
    
    public static void main(String[] args) 
        {
            String input;
            
            do{
                
                GetInput();
                Computation();
                
                do{
                    System.out.print("\nTry again? Please enter an input [y/n]: ");
                    input = in.next();
                    if(!input.equals("y") && !input.equals("n"))
                        {
                            JOptionPane.showMessageDialog(null, "Invalid Input! Please try again", "ERROR: INPUT INVALID", JOptionPane.ERROR_MESSAGE);
                        }
                    }while(!input.equals("y") && !input.equals("n"));
                
            }while(input.equals("y"));
        }
     
    public static void GetInput()
        {
            String get = JOptionPane.showInputDialog("Enter the size of an array: ");
            size = Integer.parseInt(get);
            System.out.println("Size of an a1rray: " + size);

            System.out.println();

            arr = new int[size]; 

            for(int x=0; x<arr.length; x++)
                {
                    System.out.print("Enter element of INDEX[" + x + "]: ");
                    arr[x] = in.nextInt(); 
                }

            System.out.print("\nThe elements are: ");
            for(int x=0; x<arr.length; x++)
                {
                    System.out.print(arr[x]);
                    if(x < arr.length - 2) //this condition is responsible for printing ", " until the second to the last it will print " and "
                        {
                            System.out.print(", ");
                        }
                    else if(x == arr.length - 2)
                        {
                            System.out.print(" and ");
                        }
                }
        }

    public static void Computation()
        {
            highElement = arr[0];
            lowElement = arr[0];
            highIndex = 0; 
            lowIndex = 0; 

            for(int x=0; x<arr.length; x++)
                {
                    if(arr[x] > highElement)
                        {
                            highElement = arr[x];
                            highIndex = x;
                        }
                    else if(arr[x] < lowElement)
                        {
                            lowElement = arr[x]; 
                            lowIndex = x;
                        }
                }
                System.out.println();

            System.out.println("\n=========================================================================================");
            System.out.println("RESULT OF INPUT: ");
            System.out.println("=========================================================================================");
            System.out.println("The HIGHEST element will be: " + highElement + " LOCATED at INDEX[" + highIndex + "]");
            System.out.println("=========================================================================================");
            System.out.println("The LOWEST element will be: " + lowElement + " LOCATED at INDEX[" + lowIndex + "]");
            System.out.println("=========================================================================================");
        }
   
}
