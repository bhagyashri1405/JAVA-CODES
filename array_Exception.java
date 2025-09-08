public class array_Exception{
public static void main(String args[]){
//int arr[] =new int[5];
int arr[]= {2,4,6,8,10};
try{
System.out.println(arr[5]);
}
catch(Exception e){
System.out.println("Array size is 5 you are try to access 6th element");
}
System.out.println(arr[1]);
}
}
