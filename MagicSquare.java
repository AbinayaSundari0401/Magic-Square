import java.util.*;
public class MagicSquare
{
public static void main(String[] args) {
Scanner in=new Scanner(System.in);
System.out.print("Enter the row size:");
int row,col;
   row=in.nextInt();
System.out.print("Enter the col size:");
col=in.nextInt();
int arr[][]=new int[row][col];

for(int i=0;i<row;i++){
   for(int j=0;j<col;j++){
       arr[i][j]=in.nextInt();
   }
   System.out.println();
}
int sum1=0;
int sum2=0;
for(int i=0;i<row;i++){
   for(int j=0;j<col;j++){
        if((i+j)==row-1){
            sum1+=arr[i][j];
        }
        if(i==j){
            sum2+=arr[i][j];
        }
       
   }                            
}                                    
if(sum1==sum2)
  System.out.print("Magic square");
else
  System.out.print("Not a magic square");
}                                      
}            
