public class Main {
    public static void main(String[] args) {
        Calculator myCalc = new Calculator();

        int part1 = myCalc.multiply(3, 4);
        int part2 = myCalc.multiply(5, 7);
        int sum1 = myCalc.add(part1, part2);
        int result1 = myCalc.square(sum1);

        System.out.println("Result of (3*4 + 5*7)^2 : " + result1);


        int val1 = myCalc.square(myCalc.add(4, 7));
        int val2 = myCalc.square(myCalc.add(8, 3));
        int result2 = myCalc.add(val1, val2);

        System.out.println("Result of (4+7)^2 + (8+3)^2 : " + result2);
    }
}
