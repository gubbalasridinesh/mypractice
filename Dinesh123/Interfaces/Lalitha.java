public class Lalitha {
	public static void main(String[] args) {
		int size = 10;
		int h[] = { 72, 97, 112, 112, 66, 105, 114, 116, 104, 100, 97, 121, 76, 97, 108, 105, 116, 104, 97 };
		int g[] = { 73, 76, 79, 86, 69, 85, 76, 97, 108, 105, 116, 104, 97 };

		for (int i = 0; i < h.length; i++) {
			try {

				Thread.sleep(500);
				System.out.print((char) h[i]);
			} catch (Exception e) {
			}

		}
		System.out.println();

		for (int i = size / 2; i < size; i += 2) {
			for (int j = 1; j < size - i; j += 2) {
				try {
					Thread.sleep(51);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.out.print(" ");
			}
			for (int j = 1; j < i + 1; j++) {
				try {
					Thread.sleep(52);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.err.print('L');
			}
			for (int j = 1; j < size - i + 1; j++) {
				System.out.print(" ");
			}
			for (int j = 1; j < i + 1; j++) {
				try {
					Thread.sleep(53);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.err.print('L');
			}
			System.out.println();
		}
		for (int i = size; i > 0; i--) {
			for (int j = 0; j < size - i; j++) {
				System.out.print(" ");
			}
			for (int j = 1; j < i * 2; j++) {
				try {
					Thread.sleep(54);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.err.print('L');
			}
			System.out.println();
		}
		System.out.println();
		for (int i = 0; i < g.length; i++) {
			try {
				Thread.sleep(2000);
				System.out.print((char) g[i]);
			} catch (Exception e) {
			}

		}
		System.out.println();

	}
}