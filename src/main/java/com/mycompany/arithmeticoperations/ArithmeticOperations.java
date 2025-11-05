package com.mycompany.arithmeticoperations;

import java.util.Scanner;

public class ArithmeticOperations {

   public static void main(String args[])

{

int a,b,c,d;

Scanner sc = new Scanner(System.in);

System.out.println("-----CALCULTOR USING JAVA--------");

while(true)

{

System.out.print("Enter 1st number: ");

a = sc.nextInt();

System.out.print("Enter 2nd number: ");

b = sc.nextInt();

System.out.println("1.+\n2.-\n3.*\n4./\n5.%");

System.out.print("Enter choice: ");

d = sc.nextInt();

switch(d)

{

case 1:

c = a + b;

System.out.println("Addition is "+c);

break;

case 2: c = a - b;

System.out.println("Substraction is "+c);

break;

case 3: c = a * b;

System.out.println("Multiplication is "+c);

break;

case 4:

try

{

c = a / b;

System.out.println("Division is "+c);

}

catch(Exception e)

{

System.out.println(e);

}

break;

case 5:

c = a % b;

System.out.println("Modulas is "+c);

break;

default: System.out.println("Wrong choice");

}

char choice;

System.out.print("Do you run program again(y/n?):");

choice = sc.next().charAt(0);

if (choice != 'Y' && choice != 'y')

{

break;

}

}
}
}
