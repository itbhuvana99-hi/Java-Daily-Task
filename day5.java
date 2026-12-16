//create java program that analysis a given integer and identifies its mathemetical properties.the program should accept integer and perform the following operations.



import java.util.Scanner;
public class Day5hw{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();
        int sum = 0;
        int temp = num;
        while (temp > 0) {
            int digit = temp % 10;
            sum += digit;
            temp /= 10;
        }
        System.out.println("Sum : " + sum);

        int reverse=0,temp1=num;
        while(temp1>0){
            reverse=reverse*10+temp1%10;
            temp1=temp1/10;
        }
        System.out.println("Reverse : " + reverse);

        int count=0,temp2=num;
        while(temp2>0){
            count++;
            temp2=temp2/10;
        }   
        System.out.println("Number of digits : " + count);

        int palindrome=0,temp3=num;
        while(temp3>0){
            palindrome=palindrome*10+temp3%10;
            temp3=temp3/10;
        }
        if(num==palindrome){
            System.out.println(num+" is a palindrome number");
        }
        else{
            System.out.println(num+" is not a palindrome number");
        }


        int armstrong=0,temp4=num;
        while(temp4>0){ 
            int digit=temp4%10;
            armstrong=armstrong+digit*digit*digit;
            temp4=temp4/10;
        }
        if(num==armstrong){
            System.out.println(num+" is an Armstrong number");
        }
        else{
            System.out.println(num+" is not an Armstrong number");
        }


        int prime=0;
        if(num<=1){
            System.out.println(num+" is not a prime number");
        }
        else{
            for(int i=2;i<=num/2;i++){
                if(num%i==0){
                    prime=1;
                    break;
                }
            }
            if(prime==0){
                System.out.println(num+" is a prime number");
            }
            else{
                System.out.println(num+" is not a prime number");
            }
        }


        int factorial=1;
        for(int i=1;i<=num;i++){
            factorial=factorial*i;
        }
        System.out.println("Factorial : " + factorial);
    }
}