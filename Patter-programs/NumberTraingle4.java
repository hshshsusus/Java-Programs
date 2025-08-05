public class NumberTraingle4{
	public static void main(String[] p){
	int n = 5;
	for(int i = 0; i<n; i++){
		for(int j = 0; j <n; j++){
			if(i== j+n-(i+1) || j == i+n-(j+1)){
			System.out.print("* ");
			};
		}
		System.out.println();
	}
	}
}