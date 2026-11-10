public class Block {
    private int[] numbers;

    public Block(int numNumbers) {
        numbers = new int[numNumbers];
        int notRepeatedNumbers = 0;
        while (notRepeatedNumbers < numNumbers) {
            int n = (int) (Math.random() * 49) + 1;
            boolean repeated = false;
            for (int i = 0; i < notRepeatedNumbers; i++) {
                if (numbers[i] == n) {
                    repeated = true;
                    break;
                }
            }
            if (!repeated) {
                numbers[notRepeatedNumbers] = n;
                notRepeatedNumbers++;
            }
        }

    }

    @Override
    public String toString() {
        return numbers;
    }
}

