import java.util.Scanner;

class arrmul {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int[][] a = new int[3][3];
		int[][] b = new int[3][3];
		int[][] c = new int[3][3];

		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				a[i][j] = sc.nextInt();
			}
		}

		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				b[i][j] = sc.nextInt();
			}
		}

		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				int sum = 0;
				for (int k = 0; k < 3; k++) {
					sum += a[i][k] * b[k][j];
				}
				c[i][j] = sum;
			}
		}

		System.out.println("ans ");
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(c[i][j]);
				if (j < 2) {
					System.out.print(" ");
				}
			}
			System.out.println();
		}

		sc.close();
	}
}
