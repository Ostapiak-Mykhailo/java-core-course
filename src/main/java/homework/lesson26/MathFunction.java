package homework.lesson26;

public class MathFunction {

    public static void main(String[] args) {

        System.out.println(convertToHigherOrder(0.07));
        System.out.println(convertToHigherOrder(0.7));
        System.out.println(convertToHigherOrder(7));
        System.out.println(convertToHigherOrder(23));
        System.out.println(convertToHigherOrder(1032));
        System.out.println(convertToHigherOrder(100));
    }

    static double convertToHigherOrder(double n) {
        double numberPower = findLog(n);
        return Math.pow(10, numberPower);
    }

    private static double findLog(double n) {
        double log10 = Math.log10(n);
        return roundLogToHigherPower(log10);
    }

    private static double roundLogToHigherPower(double log) {
        return Math.ceil(log);
    }
}
