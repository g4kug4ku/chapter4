package chapter4;

public class Code4_20 {

	public static void main(String[] args) {
		// 練習4-1
		int[] points = new int[4];
		double[] weights = new double[5];
		boolean[] answers = new boolean[3];
		String[] names = new String[3];
		// 練習4-2
		int[] moneyList = {121902, 8302, 55100};
		for (int i = 0; i < moneyList.length; i++) {
			System.out.println(moneyList[i]);
		}
		for (int wallet : moneyList) {
			System.out.println(wallet);
		}

	}

}
