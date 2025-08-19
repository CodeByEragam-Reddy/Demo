package basicclass;

import java.util.Scanner;

public class SUm_range {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter  m values");
		int m = sc.nextInt();
		System.out.println("Enter  n values");
		int n = sc.nextInt();
		
		//print a range sum
		int sum = 0;
		for(int i=m; i<=n; i++) {
			sum = sum +i;
		}
		System.out.println(sum);
		sc.close();
	}

}
