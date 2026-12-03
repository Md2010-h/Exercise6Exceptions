//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Locale;

import java.util.Locale;
import java.util.*;

void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.


// Question 1


    {
        Scanner input = new Scanner(System.in);
        System.out.println("Question number 1");
        System.out.println("Enter two  number");

        try {

            double number1 = input.nextDouble();
            double number2 = input.nextDouble();

            System.out.println(number1 + " + " + number2 + " = " + (number1 + number2));
            System.out.println(number1 + " - " + number2 + " = " + (number1 - number2));
            System.out.println(number1 + " * " + number2 + " = " + (number1 * number2));
            System.out.println(number1 + " / " + number2 + " = " + (number1 / number2));
            System.out.println(number1 + " % " + number2 + " = " + (number1 % number2));

        }catch (ArithmeticException a){
            System.out.println(a.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("just enter a number for calculate dont enter string");
        }catch(Exception e){
            System.out.println(e.getMessage());
    }finally{

        }

    }



// End of question 1



    //Question 2

    {

        Scanner input = new Scanner(System.in);
            System.out.println("Enter number for multiplication table");
        try {
            int number = Integer.parseInt(input.next());

            for (int i = 1; i <= 10; i++) {
                System.out.println(number + " * " + i + " = " + (number * i));
            }

        }catch (NumberFormatException e){
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {

        }
    }


//End of question 2



    //Question  3

    {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter radius");
        try {
            double radius = input.nextDouble();

            System.out.println("Perimeter = " + 2 * Math.PI * radius);
            System.out.println("Area = " + Math.PI * Math.pow(radius, 2));
        }catch (InputMismatchException s){
            System.out.println(s.getMessage());
        }catch(Exception e){
            System.out.println(e.getMessage());
        }finally {

        }


    }


    //End of question  3






    //question number 4

    {
Scanner input =new Scanner(System.in);

            System.out.println("Enter integers numbers to the count of numbers to calculate the average and if you finish enter 0 for stop");

try {
   int nums = 0;
//    nums = input.nextInt();
     nums = Integer.parseInt(input.next());
    int i = 0;
    double numbersSum = 0;

    for (i = 0; nums != 0; i++) {

        numbersSum = numbersSum + nums;
        nums = input.nextInt();
    }

    System.out.println("The average of your numbers: " + numbersSum / i);
}catch (NumberFormatException s){
    System.out.println(s.getMessage());
} catch (InputMismatchException e){
    System.out.println(e.getMessage());
}finally{

}



    }

    //end question number 4






    //question number 5

    {
        Scanner input = new Scanner(System.in);

        try {
            System.out.println("Enter three numbers");
            System.out.println("Enter the first Number");
            int number1 = input.nextInt();
            System.out.println("Enter the second Number");
            int number2 = input.nextInt();
            System.out.println("Enter the third Number");
            int number3 = input.nextInt();
            sum(number1, number2, number3);

        } catch (InputMismatchException n) {
            System.out.println("just enter a number");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {

        }
    }
        //end question number 5


        //Question 6


        {
            Scanner input  = new Scanner(System.in);
            try {
                System.out.println("Enter your word");

                String UserWord = input.nextLine();
                StringBuilder sb = new StringBuilder();


                for (int i = UserWord.length() - 1; i >= 0; i--) {
                    sb.append(UserWord.charAt(i));


                }
                System.out.println(sb.toString());
            } catch (Exception o) {
                System.out.println(o.getMessage());
            } finally {

            }


        }

        //End of question 6


        //question number 7
        {


            Scanner input = new Scanner(System.in);

            try {
                System.out.println("Enter number to check it is even or odd");
                int numberCheck = Integer.parseInt(input.next());
                check(numberCheck);
            } catch (NumberFormatException n) {
                System.out.println(n.getMessage());
            } catch (Exception o) {
                System.out.println(o.getMessage());
            } finally {

            }

        }


        //end question number 7


        //question number 8


        {
            Scanner input = new Scanner(System.in);
            input.useLocale(Locale.US);
            System.out.println("Enter temratures in Centigrade to converted to Fahrenheit");

            try {

                double Centigrade = input.nextDouble();

                System.out.println("Temperature in Fahrenheit is: " + (Centigrade * 9 / 5 + 32));
            } catch (InputMismatchException e) {
                System.out.println("just enter a number ");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            } finally {

            }
        }


//End of question 8


        //done

        //Question 9
        {

            Scanner input = new Scanner(System.in);


            System.out.println("Enter text");
            try {
                String text = input.nextLine();
                System.out.println("Enter a number");
                int index = input.nextInt();

                System.out.println(text.charAt(index));
            } catch (StringIndexOutOfBoundsException s) {
                System.out.println(s.getMessage());
            } catch (Exception e) {

            } finally {

            }


        }
        //End of question 9


        //Qestion 10

        {

            Scanner input = new Scanner(System.in);


            System.out.println("Enter the Width and Height to calculate area and perimeter of a rectangle.");

            System.out.println("Enter the Width");
            try {
                double width = input.nextDouble();

                System.out.println("Enter the Height");

                double height = input.nextDouble();

                System.out.println("Area is: " + (width * height));
                System.out.println("Area is: " + (2 * (width + height)));
            } catch (InputMismatchException i) {
                System.out.println("just enter number");
            } catch (Exception e) {

            } finally {

            }
        }
        //End of question 10


        //question 11


        {

            Scanner input = new Scanner(System.in);
            try {
                System.out.println("Enter two integer to compare");

                System.out.println("Enter first number");
                int firstNumber = Integer.parseInt(input.next());
                System.out.println("Enter second number");
                int secondNumber = Integer.parseInt(input.next());
                compare(firstNumber, secondNumber);


            } catch (NumberFormatException n) {
                System.out.println(n.getMessage());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            } finally {

            }

        }
        //end question 11


        //Question 12

        {

            Scanner input = new Scanner(System.in);

            System.out.println("Enter second to convert to hours");
            System.out.println("Enter seconds");
            try {
                long second = input.nextLong();

                long hours = second / 3600;
                long minutes = (second % 3600) / 60;
                long remainSecond = second % 60;

                System.out.println(hours + ":" + minutes + ":" + remainSecond);
            } catch (InputMismatchException i) {
                System.out.println("just enter a number");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            } finally {

            }

        }
//End of question 12


//Question 13

        {
            Scanner input = new Scanner(System.in);

            System.out.println("Enter four integers to check are equal or not");
            try {
                System.out.println("Enter first number");
                int first_number = Integer.parseInt(input.next());

                System.out.println("Enter second number");
                int second_number = Integer.parseInt(input.next());

                System.out.println("Enter third number");
                int third_number = Integer.parseInt(input.next());

                System.out.println("Enter fourth number");
                int fourth_number = Integer.parseInt(input.next());

                checkEqual(first_number, second_number, third_number, fourth_number);

            } catch (NumberFormatException n) {
                System.out.println(n.getMessage());
            } catch (Exception e) {

            } finally {

            }


        }
//End of question 13


        //Question 14

        {
            Scanner input = new Scanner(System.in);

            try {
                System.out.println("Enter integer number to check type of number (negative , zero , positive");
                int checkNumber1 = Integer.parseInt(input.next());
                check1(checkNumber1);
            } catch (NumberFormatException n) {
                System.out.println(n.getMessage());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            } finally {

            }


        }
        //End of question 14


//Question 15


        {

            Scanner input = new Scanner(System.in);


            System.out.println(" display the count of positive, negative and zeros entered");


            try {
                int nums = Integer.parseInt(input.next());

                find(nums);
            } catch (NumberFormatException n) {
                System.out.println(n.getMessage());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            } finally {
                System.out.println("Program finished well");
            }

        }
//End of question 15


        //Question 16
        {
            Scanner input = new Scanner(System.in);

            try {
                System.out.println("Enter Number");
                int number = Integer.parseInt(input.next());
                revNum(number);
            } catch (NumberFormatException n) {
                System.out.println(n.getMessage());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            } finally {

            }

        }
        //End of question 16


        //Question 17
//solve

        {
            Scanner input = new Scanner(System.in);

            System.out.println("Enter numbers and 0 stop to end program");
            try {
                int nums = Integer.parseInt(input.next());
                largest(nums);
            } catch (NumberFormatException n) {
                System.out.println(n.getMessage());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            } finally {

            }

        }
        //End of question 17


//question 18
        {
            Scanner input = new Scanner(System.in);

            try {
                System.out.println("Enter text");

                String text = input.nextLine();
                check_a(text);
            } catch (InputMismatchException b) {
                System.out.println(b.getMessage());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            } finally {

            }

        }
//End of question 18



}// end main method




// method question 7

static int check(int c) throws Exception{



    if (c % 2 == 0) {
        System.out.println("The number " + c + " are even");
    } else {
        System.out.println("The number " + c + " are odd");
    }
    return c;
}


    //end method question 7



// method question number 5

static int sum(int num1,int num2,int num3) throws Exception{

    int sumOfNumber1and2 = 0;
    sumOfNumber1and2 = num1 + num2;


    if (sumOfNumber1and2 == num3) {
        System.out.println("The sums of number " + num1 + " and " + num2 + " are equal the third number: " + num3);
        System.out.println("The result is: true");
    } else {
        System.out.println("The result are: false");
    }
    return sumOfNumber1and2;
}


// end method number 5


//method question 11

static int compare(int number1,int number2) throws Exception{



    if (number1 != number2) {
        System.out.println(number1 + " != " + number2);
    } else {
        System.out.println(number1 + " = " + number2);
    }

    if (number1 < number2) {
        System.out.println(number1 + " < " + number2);
    } else {
        System.out.println(number1 + " not smaller than " + number2);
    }

    if (number1 <= number2) {
        System.out.println(number1 + " <= " + number2);
    } else {
        System.out.println(number1 + " not smaller than or equal " + number2);
    }

    return number1;

} // end method question 11



static int checkEqual(int num1,int num2,int num3,int num4) throws Exception{

    if (num1 == num2 && num3 == num4 && num1 == num3 && num2 == num4) {
        System.out.println("The numbers are equal");
    } else {
        System.out.println("The numbers are not equal");
    }
    return num1;
}


//method question 14
static int check1(int num) throws Exception{

    if (num < 0) {
        System.out.println("Number is negative");
    } else if (num == 0) {
        System.out.println("Number is Zero");

    } else if (num > 0) {
        System.out.println("The number is positive");

    } else {
        System.out.println("Invalid input");
    }
    return num;
}



//method question 15
static  int find(int nums) throws Exception{
    Scanner input = new Scanner(System.in);

    int positve_counter = 0;
    int Zero_counter = 0;
    int negative_counter = 0;

    for(int i =0; nums!=-1;i++){
        if (nums > 0){
            positve_counter = positve_counter + 1;
        }else if(nums == 0){
            Zero_counter = Zero_counter +1;
        }else if(nums < 0){
            negative_counter = negative_counter +1;
        }
        nums = input.nextInt();
    }





    System.out.println("number of positive: " + positve_counter);
    System.out.println("number of Zero: " + Zero_counter);
    System.out.println("number of negative: " + negative_counter);
return nums;
}//end method question 15



//method question number 16
static int revNum(int number)throws Exception{


    int revNumber =0;
    while(number !=0){
        int dig = number%10;
        revNumber = revNumber * 10 + dig;
        number = number /10;
    }
    System.out.println("reversed number: " + revNumber);
    return number;
}



//method question 17
static int largest(int nums)throws Exception{
    Scanner input = new Scanner(System.in);

    int large_number = 0;
    int small_number = Integer.parseInt(input.next());

    int i = 0;


    for (i = 0; nums != 0; i++) {
        if (nums > large_number) {
            large_number = nums;


        } else if (nums < small_number) {
            small_number = nums;
        }
        nums = input.nextInt();
    }

    System.out.println("The large number: " + small_number);
    System.out.println("The small number: " + large_number);
return nums;
}



//method question number 18
static String check_a(String text1)throws Exception{



    int count = 0;
    for(int i = 0; i<text1.length();i++){
        if(text1.charAt(i) == 'a'){
            count++;
        }
    }
    System.out.println("Number of a: " + count);

return text1;
}