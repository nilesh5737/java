

                     // Multidimentional array
/*
    Multidimensional Arrays are an Array of Arrays. Each elements of an M-D array is an array itself. 
    Marks in the previous example was a 1-D array.
*/
public class main28
{
    public static void main(String[] args )
    {
        int flats[][] = new int[2][3];     // 2-D array
        int arrr1[][][] = new int[2][3][3];
        flats[0][0] = 101;
        flats[0][1] = 201;
        flats[0][2] = 301;
        flats[1][0] = 401;
        flats[1][1] = 501;
        flats[1][2] = 601;
        //System.out.println(flats[1][0]);
        
        for(int i=0; i<flats.length; i++)
        {
            for(int j=0; j<flats[i].length; j++)
            {
                System.out.print(flats[i][j]);
                System.out.print("  ");
            }

            System.out.println();
        }

    }
}