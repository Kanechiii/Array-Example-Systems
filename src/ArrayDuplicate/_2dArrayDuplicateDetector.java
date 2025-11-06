package ArrayDuplicate;
import java.util.*;
import javax.swing.*;

public class _2dArrayDuplicateDetector {
    
    static Scanner in = new Scanner(System.in);
    static int arr[][];
    static int row;
    static int column;
    
    public static void main(String[] args) 
        { 
            String input; 

            do {

                GetInput();
                Computation();
                
                do {
                    System.out.print("\nTry again? Please enter an input [y/n]: ");
                    input = in.next(); 
                    if(!input.equals("y") && !input.equals("n"))
                        {
                            JOptionPane.showMessageDialog(null, "Invalid Input! Please try again", "ERROR: INVALID INPUT", JOptionPane.ERROR_MESSAGE);
                        }
                    }while(!input.equals("y") && !input.equals("n"));
                
                }while(input.equals("y"));
        }
    
    public static void GetInput()
        {
            String get = JOptionPane.showInputDialog("Enter number of ROW: ");
            row = Integer.parseInt(get);
            String get1 = JOptionPane.showInputDialog("Enter number of COLUMN: ");
            column = Integer.parseInt(get1);
            System.out.println("Number of ROW: " + row);
            System.out.println("Number of COLUMN: " + column);

            arr = new int[row][column];

            System.out.println();

            for(int x=0; x<row; x++)
                {
                    for(int z=0; z<column; z++)
                        {
                            System.out.print("Enter element of INDEX[" + x + "][" + z + "]: ");
                            arr[x][z] = in.nextInt();
                        }
                }

            System.out.println("\nThe elements are: ");
            for(int x=0; x<row; x++)
                {
                    for(int z=0; z<column; z++)
                        {
                            System.out.print(arr[x][z] + "\t");
                        }
                        System.out.println();
                } 
        }
    
    public static void Computation()
        {
            System.out.println("\n===========================================================================");
            System.out.println("RESULT OF INPUT: ");
            System.out.println("===========================================================================");
            boolean counted[][] = new boolean[row][column];
            boolean duplicate = false;

            for(int x=0; x<row; x++)
                {
                    for(int z=0; z<column; z++)
                        {
                            if(counted[x][z])
                                {
                                    continue; 
                                }

                            int count = 1;
                            String position = " INDEX[" + x + "][" + z + "]"; 

                            for(int i=x; i<row; i++) //we add this for-loop to check duplicated element across the row 
                                {
                                    int start; 
                                    if(i == x) //we add this if-else to determine where to start the checking process
                                        {
                                            start = z + 1; //we put z+1 so that when it check using comparisson it will not compare the same column but the next one 
                                        }
                                    else 
                                        {
                                            start = 0; 
                                        }

                                    for(int k=start; k<column; k++) //we add this for-loop to check duplicated element across the column  
                                        {
                                            if(arr[x][z] == arr[i][k]) //this if statement that is responsible if element got duplicated either row and column 
                                                {
                                                    counted[i][k] = true; //since this will be true, this is mark as counted, and it won't be check anymore
                                                    count ++; //this increases to determine how many times the element got duplicated <=2
                                                    position += " INDEX[" + i + "][" + k + "]"; //we add this syntax to first collect all the index position of duplicated elements to print it once not separately
                                                }
                                        }
                                }       
                            
                            //(count > 1) so element more than 1 can only be recognize as duplicated elements
                            if(count > 1)
                                {
                                    duplicate = true; 
                                    System.out.println("The ELEMENT " + arr[x][z] + " is duplicated: " + count + " TIMES at" + position);
                                    System.out.println("===========================================================================");
                                }
                        }
                }
                if(!duplicate)
                    {
                        System.out.println("There are NO elements duplicated in this array!");
                        System.out.println("===========================================================================");
                    } 
        }
    
}
