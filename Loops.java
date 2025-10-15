import java.util.Scanner;

public class Loops {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		
		/* 1- Write a program that prints the numbers from 1 to 100 such that:
		If the number is a multiple of 3, you need to print "Fizz" instead of that
		number, If the number is a multiple of 5, you need to print "Buzz" instead of that number.
		If the number is a multiple of both 3 and 5, you need to print "FizzBuzz" instead of that number.
		 */
		for (int i=1;i<=100;i++) {
			
			if(i%3==0 && i%5==0) {
				System.out.println("FizzBuzz");  // the order of the checking is important
			}else if(i%3==0) {
				System.out.println("Fizz");
			}else if(i%5==0) {
				System.out.println("Buzz");
			}else {
				System.out.println(i);
			}
		}
		
		
		/* 2- Write a Java program to reverse a string.  */
		
		System.out.print("Enter a string to Reverse it: ");
		String sentence = input.nextLine();
		
		System.out.print("The reversed sting is: ");
		for (int i=sentence.length()-1; i >=0; i--) {
			System.out.print(sentence.charAt(i));  // make sure to print a new line next program.
		}
		
		
		
		/* 3-Write a program to find the factorial value of any number entered
		through the keyboard. */
		
		System.out.print("\nEnter a number to find it's factorial: ");
		int finput = input.nextInt(); // this input will change down in the loop.
		for (int i=finput-1; i >= 1 ; i--) {
			finput*= i;  // i will start from input and goes down one each iteration. 
		}
		System.out.println(finput);
		
		/* 4-Two numbers are entered through the keyboard. Write a program to find
		the value of one number raised to the power of another. (Do not use Java
		built-in method) */
		
		System.out.println("enter two numbers");
		System.out.print("Number: ");
		int number = input.nextInt(); 
		System.out.print("To the power of: ");
		int powerOf = input.nextInt(); // number of iteration aka to the power of a number
		
		int multipliedBySelf = number;  // same as before.but we don't want the number to change so we copy it to a new int.
		System.out.print(number +"^"+ powerOf + " = " );
		
		for (int i = 1; i<powerOf; i++) {
			number *= multipliedBySelf; // will multiply  the number by it self ( multipliedBySelf will stay the same is the input), 
		}
		System.out.println(number);
	
	
	
	/* 5-Write a program that reads a set of integers, and then prints the sum of
	the even and odd integers. */

	System.out.println("Enter numbers to find the sum of odd and even numbers (0 to exit) "); 
	int numberToSum = input.nextInt(); //inputs and results
	int evenResult = 0; 
	int oddResult = 0;
	
	while (numberToSum != 0) // 0 should be the exit because it doesn't affect negative or positive numbers when added, and the user needs an exit option.
	{
		
		if (numberToSum % 2 ==0) {
			evenResult += numberToSum;
		}else {
			oddResult += numberToSum;
		}
		
		System.out.println("Enter numbers to find the sum of odd and even numbers (0 to exit) ");  // remember to always include the input if you wanna continue asking the prompt.
		numberToSum = input.nextInt();
	}
	System.out.println("Sum Of even numbers = " + evenResult +"\nSum of odd numbers = " + oddResult);
	
		
	
	/*6-Write a program that prompts the user to input a positive integer. It
	should then output a message indicating whether the number is a prime
	number. */
	
	System.out.println(" Enter a positive number greater than 1 to check it it's a prime number (-1 to exit)"); 
	int num = input.nextInt();
	
	while (num != -1) {
		
		boolean isPrime= true; // decide if a number is prime or not. (note, remember to always include similar variables in the loop, it might ruin it if it's outside)
		if (num <= 1) {
			System.out.println("Enter a positive number greater than 1 "); // skips to the prompt at bottom.
		} else if (num == 2) {
			System.out.println("2 Is a prime number"); // exception from my program (it will be false in the reminder condition at the bottom)
		} else {
			
				for(int i=2; i<num; i++) {
					if(num % i == 0) {
						isPrime = false; 
						break; // this loop checks if any number can be divided by any number that is less than itself, pretty much brute forcing.
					}
				} 
			
		if (isPrime) {
				System.out.println(num + " Is a prime number"); // checks the flag if it's still true.
		} else {
				System.out.println(num + " Is not prime number");
			}
		}
		
		System.out.println(" Enter a positive number greater than 1 to check it it's a prime number (-1 to exit)"); 
		num = input.nextInt();
	}
	System.out.println("Program ended");	
		
	
	/* 7- Use a for loop to print headings for four weeks (Weeks 1 - 4). Then use
	another for loop to print the days (Days 1 -7) for each week.
	Expected Output: 
	 */
	
	
	for (int w =1; w<=4; w++) {
		System.out.println("Week " + w); // w for weeks, d for days.
		for(int d=1; d<=7; d++) {
			System.out.println("day" + d);
		}
	}
	
	input.nextLine(); // fixing scanner 
	
	/* 8- Write a program thats check if the word is a palindrome or not. hint: A
	string is said to be a palindrome if it is the same if we start reading it from
	left to right or right to left. 
	  */
	
		System.out.print("Enter a word to check if it's a palindrome: ");
		String word = input.nextLine();
		String rWord ="";
		
		for (int i=word.length()-1; i >=0; i--) {
			rWord += word.charAt(i);		// adds to the empty string, starting from the last char of the input word and going down.
			}
		
		System.out.println("The word from left to right is:  " + rWord);
		if (rWord.equalsIgnoreCase(word)) {
			System.out.print("The word is indeed palindrome ");
		}else {
			System.out.print("The word is not palindrome ");
		}
		

	}
}

