public class hc {
	public static void main(String[] args) {
		int[] array = { 2, 0, 0, 1, 0, 1, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0, 1 };
		String ParityScheme = "odd";
		int arraylength = array.length;

		// h1
		int h1 = 0;
		int s1 = 0;
		for (int i = 2; i < arraylength; i += 2) {
			s1 = s1 + array[i];
			if (i + 1 < arraylength) {
				s1 = s1 + array[i + 1];
			}
			if (i + 2 < arraylength) {
				s1 = s1 + array[i + 2];
			}

			if (ParityScheme.equals("odd")) {
				int r = s1 % 2;
				if (r != 0) {
					h1 = 0;
				} else {
					h1 = 1;
				}
			}
		}
		System.out.println("h1 is" +h1);
		System.out.println(s1);
		System.out.println(arraylength);
		System.out.println("...........");

		// h2
		int h2 = 0, s2 = 0;
		for (int i = 2; i < arraylength; i += 4) {
			s2 = s2 + array[i];
			if (i + 1 < arraylength) {
				s2 = s2 + array[i + 1];
			}
			if (i + 2 < arraylength) {
				s2 = s2 + array[i + 2];
			}

			if (ParityScheme.equals("odd")) {
				int r = s2 % 2;
				if (r != 0) {
					h2 = 0;
				} else {
					h2 = 1;
				}
			}
		}
		System.out.println("h2 is"+h2);
		System.out.println(s2);
		System.out.println(arraylength);
		System.out.println("...........");

		// h3
		int h3 = 0;
		int s3 = 0;
		for (int i = 3; i < arraylength; i += 8) {
			s3 = s3 + array[i];
			if (i + 1 < arraylength) {
				s3 = s3 + array[i + 1];
			}
			if (i + 2 < arraylength) {
				s3 = s3 + array[i + 2];
			}
			if (i + 3 < arraylength) {
				s3 = s3 + array[i + 3];
			}
			if (ParityScheme.equals("odd")) {
				int r = s3 % 2;
				if (r != 0) {
					h3 = 0;
				} else {
					h3 = 1;
				}
			}
		}
		System.out.println(h3);
		System.out.println(s3);
		System.out.println(arraylength);
		System.out.println("...........");

		// h1
		int h4 = 0;
		int s4 = 0;
		for (int i = 2; i < arraylength; i += 16) {
			s4 = s4 + array[i];
			if (i + 1 < arraylength) {
				s4 = s4 + array[i + 1];
			}
			if (i + 2 < arraylength) {
				s4 = s4 + array[i + 2];
			}
				if (i + 3 < arraylength) {
				s4 = s4 + array[i + 3];
			}
				if (i + 4 < arraylength) {
				s4 = s4 + array[i + 4];
			}
				if (i + 5 < arraylength) {
				s4 = s4 + array[i + 5];
			}
				if (i + 6 < arraylength) {
				s4 = s4 + array[i + 6];
			}
				if (i + 7 < arraylength) {
				s4 = s4 + array[i + 7];
			}


			if (ParityScheme.equals("odd")) {
				int r = s4 % 2;
				if (r != 0) {
					h4 = 0;
				} else {
					h4 = 1;
				}
			}
		}
		System.out.println(h4);
		System.out.println(s4);
		System.out.println(arraylength);
		

	}
}
