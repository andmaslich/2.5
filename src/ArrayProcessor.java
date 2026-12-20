public class ArrayProcessor {
    private static final int SIZE = 4;

    public static int processArray(String[][] array) throws MyArraySizeException, MyArrayDataException {
        if (array.length != SIZE) {
            throw new MyArraySizeException(
                    "Массив должен быть размером 4х4, а получен: " + array.length + "x" + getCols(array));
        }
        for (String[] row : array) {
            if (row.length != SIZE) {
                throw new MyArraySizeException(
                        "Массив должен быть размером 4х4, а получена строка длиной " + row.length);
            }
        }

        int sum = 0;
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                try {
                    sum += Integer.parseInt(array[i][j].trim());
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException(i, j,
                            "Неверные данные в ячейке [" + i + "][" + j + "]: \"" + array[i][j] + "\" — это не число");
                }
            }
        }
        return sum;
    }

    private static int getCols(String[][] array) {
        return array.length == 0 ? 0 : array[0].length;
    }
}
