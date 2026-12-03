import java.util.Scanner;
public class LinearSearch{
public static int linear_search(int[] arr, int n, int key){
for(int i=0; i<n; i++){
if(arr[i]==key){
return i+1;
}
}
return -1;
}
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.print("Enter number of elements:");
int n =sc.nextInt();
int[] arr= new int[n];
System.out.print("Enter " +n+ "element: ");
for(int i=0; i<n; i++){
arr[i]=sc.nextInt();
}
System.out.print("Enter key to Search: ");
int key = sc.nextInt();
int pos = linear_search(arr,n,key);
if(pos!=-1){
System.out.println("key " + key + "found at position: " + pos);
} else {
System.out.println("key not found");
}
}
}
