class arr2 {
	public static void main(String[] args) {
		String[][] me = {
				{"5", "9", "0", "0", "1", "1", "4", "2", "5"},
				{"s", "e", "m", " ", "4"}
		};

		for (int i = 0; i < me.length; i++) {
			for (int j = 0; j < me[i].length; j++) {
				System.out.print(me[i][j]);
			}
			System.out.println();
		}
	}
}