public class NumberTraingle3{
	public static void main(String[] p){
	int n = 5;
	for(int i = 1; i<=n; i++){
		for(int j = 0; j <= n-i; j++){
		System.out.print(j+1 + " ");
		}
		System.out.println();
	}
	}
}