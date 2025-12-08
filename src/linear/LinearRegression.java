package linear;

public class LinearRegression {

    int dataPoint;
    int[] value1;
    int[] value2;

    public LinearRegression(int dataPoint, int[] value2, int[] value1) {
        this.dataPoint = dataPoint;
        this.value1 = value1;
        this.value2 = value2;
    }

    public int getDataPoint() {
        return dataPoint;
    }


    public int[] getValue2() {
        return value2;
    }

    public void setValue2(int[] value2) {
        this.value2 = value2;
    }

    public int[] getValue1() {
        return value1;
    }

    public void setValue1(int[] value1) {
        this.value1 = value1;
    }

    public int[] productOfValue1AndValue2() {
        int[] value1TimesValue2 = new int[dataPoint];
        for (int count = 0; count < dataPoint; count++) {
            value1TimesValue2[count] = value1[count] * value2[count];

        }
        return value1TimesValue2;
    }

    public int getSumOfNumbers(int[] numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }

}