public class FindNegativeNo {

public static void main(String[] p){

int arr[] = {2,5,-4,-2,-9};

int smallest = arr[0];
for(int i=0; i<arr.length; i++){
	if(arr[i]<arr[0]){
		smallest=arr[i];
	}
}
	System.out.println(smallest);
}}