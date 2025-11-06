package ArraySummation;
import java.util.*;
import javax.swing.*;

public class _2dArraySummationGenerator {
    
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
                            JOptionPane.showMessageDialog(null, "Invalid Input! Please try again", "ERROR: INPUT INVALID", JOptionPane.ERROR_MESSAGE);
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
        int sumRow[][] = new int[row][1];     // 2D array for row sums
        int sumCol[][] = new int[1][column];  // 2D array for column sums

        // Compute sums for rows and columns
        for(int x = 0; x < row; x++) {
            for(int z = 0; z < column; z++) {
                sumRow[x][0] += arr[x][z];
                sumCol[0][z] += arr[x][z];
            }
        }

        System.out.println("\n=========================================================================================");
        System.out.println("SUMMATION RESULT OF EACH ROW AND COLUMNS: ");
        System.out.println("=========================================================================================");

        for (int x = 0; x < row; x++)
            {
                for (int z = 0; z < column; z++) 
                    {
                        System.out.print(arr[x][z] + "\t");
                    }
            
                if (x < column)  //responsible for checking if row is greater than column, the extra column will result to 0 since it doesnt exist based on input of user
                    {
                        System.out.println("| SUM of ROW[" + (x + 1) + "] = " + sumRow[x][0] + ", " + "COLUMN[" + (x + 1) + "] = " + sumCol[0][x]);
                    } 
                else 
                    {
                        System.out.println("| SUM of ROW[" + (x + 1) + "] = " + sumRow[x][0] + ", " + "COLUMN[" + (x + 1) + "] = " + "0");
                    }
            }

            if (column > row) //responsible for checking if column is greater than row, the extra row will result to 0 since it doesnt exist based on input of user
                {
                for (int x = row; x < column; x++) 
                    {
                        for (int z = 0; z < column; z++) 
                        {
                            System.out.printf("%-8s", "");
                        }
                        System.out.println("| SUM of ROW[" + (x + 1) + "] = " + "0" + ", " + "COLUMN[" + (x + 1) + "] = " + sumCol[0][x]);
                    }
                }
            System.out.println("=========================================================================================");
        }
    
}
