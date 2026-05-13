
public static void main(String[] args) {
    int mas [] [] = new int[100] [8];
    DecimalFormat df = new DecimalFormat("#.#");
    double b;
    for (int i = 0; i < 100; i++) {
        System.out.print("[");
        for (int j = 0; j < 8; j++) {
            mas[i] [j] = (int)Math.round(Math.random() * 9);
            if (j == 7) {
                System.out.print(mas[i][j]);
            }
            else {
                System.out.print(mas[i][j] + ",");
            }
        }
        System.out.print("] -> [");
        Arrays.sort(mas[i]);
        for (int j = 0; j < 8; j++) {
            if (j == 7) {
                System.out.print(mas[i][j]);
            }
            else {
                System.out.print(mas[i][j] + ",");
            }
        }
        b = (double) (mas[i][3] + mas[i][4]) / 2;
        System.out.println("] -> [" + df.format(b) + "]");
    }
}