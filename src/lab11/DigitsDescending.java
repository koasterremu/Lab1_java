package lab11;

import java.util.Arrays;

public class DigitsDescending {

	public static int sortDigitsDescending(int num) {
		if (num < 0) {
			throw new IllegalArgumentException("Input phải là số nguyên không âm.");
		}

		char[] digits = String.valueOf(num).toCharArray();

		Arrays.sort(digits);

		for (int i = 0, j = digits.length - 1; i < j; i++, j--) {
			char tmp = digits[i];
			digits[i] = digits[j];
			digits[j] = tmp;
		}

		long result = 0;
		for (char c : digits) {
			result = result * 10 + (c - '0');
			if (result > Integer.MAX_VALUE) {
				throw new ArithmeticException("Kết quả vượt quá giới hạn int.");
			}
		}
		return (int) result;
	}

	public static void main(String[] args) {
		int[] tests = { 42145, 145263, 0, 1002003 };
		for (int n : tests) {
			System.out.println("Input: " + n + " -> Output: " + sortDigitsDescending(n));
		}
	}
}
