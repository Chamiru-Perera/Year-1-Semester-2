public class Calculator {
    public int add(int a,int b){
        return a + b;
    }
    public int multiply(int a,int b){
        return a * b;
    }
    public int square(int a){
        return a * a;
    }
    public static void main(String[] args){
        Calculator calc = new Calculator();
        int first1 = calc.multiply(3, 4);
        int second2 = calc.multiply(5, 7);
        int sum = first1 + second2;
        int answer = calc.square(sum);

        int sum1 = calc.add(4, 7);
        int answer1 = calc.square(sum1);
        int sum2 = calc.add(8, 3);
        int answer2 = calc.square(sum2);
        int finalanswer = answer1 + answer2;

        System.out.println("answer :" + answer);
        System.out.println("finalanswer :" + finalanswer);

    }
}
