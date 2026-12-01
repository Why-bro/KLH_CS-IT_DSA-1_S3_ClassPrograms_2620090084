public class ArrayReversePrint {
public static void main(String[] args) {
int [] arr = {10,20,30,40,50};
int n = arr.length;
System.out.print("Original array: ");
for(int i=0;i<n;i++){
System.out.print(arr[i] + " ");
}
System.out.print("\n");
System.out.print("Array in reverse order: ");
 for(int i=n-1;i>=0;i--){
System.out.print(arr[i] + " ");
}
}
}