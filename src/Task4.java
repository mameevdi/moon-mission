import java.util.Scanner;
public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int digit;
        int sum = 0;
        int count = 0;
        int numb71 = 0;
        while (number != 0){
            digit = number%10;
            if(digit%2==0){
                count++;
            }
            if ((digit == 7)||(digit == 1)){
                numb71 = 1;
            }
            sum = sum + digit;
            number = number/10;
        }
        System.out.println(Math.abs(sum));
        System.out.println("Количество чётных чисел = " + count);
        if(numb71 == 0){
            System.out.println("В числе не встречается число 1 или 7");
        } else {
            System.out.println("В числе встречается число 1 или 7");
        }
    }
}
