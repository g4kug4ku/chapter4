package chapter4;

public class Code4_22 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		int[] numbers = {3, 4, 9};
		System.out.println("1桁の数字を入力してください");
		int input = new java.util.Scanner(System.in).nextInt();
		for (int result : numbers) {
			if (result == input) {
				System.out.println("アタリ！");
			}
		}

	}

}
