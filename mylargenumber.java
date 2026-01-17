package project3;
//mylargenumber.java
//CSCI 1302
//Project 3
//11/21/2025

import java.util.Scanner;

public class mylargenumber {
 private static final long THOUSAND     = 1_000L;
 private static final long MILLION      = 1_000_000L;
 private static final long BILLION      = 1_000_000_000L;
 private static final long TRILLION     = 1_000_000_000_000L;
 private static final long QUADRILLION  = 1_000_000_000_000_000L;
 private static final long QUINTILLION  = 1_000_000_000_000_000_000L;
 private static final String[] SMALL = {
     "zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine",
     "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen",
     "sixteen", "seventeen", "eighteen", "nineteen"
 };
 private static final String[] TENS = {
     "", "", "twenty", "thirty", "forty", "fifty",
     "sixty", "seventy", "eighty", "ninety"
 };
 public static void main(String[] args) {
     Scanner in = new Scanner(System.in);
     System.out.print("Enter an integer (0 to about 9.2 quintillion): ");
     String input = in.nextLine().trim();
     try {
         if (!input.matches("-?\\d+")) {
             System.out.println("Error: That is not a valid whole number.");
             return;}
         boolean negative = input.startsWith("-");
         String digitsOnly = negative ? input.substring(1) : input;

         // Digit length check
         if (digitsOnly.length() > 19) {
             System.out.println("Error: Number is too large (more than 19 digits).");
             return; }
         long value;
         try {
             value = Long.parseLong(input);
         } catch (NumberFormatException e) {
             System.out.println("Error: Number is outside the range of a Java long.");
             return; }
         if (value < 0) {
             System.out.println("Error: Number too low (number is below 0)");
             return; }
         if (value > Long.MAX_VALUE) {
             System.out.println("Error: Number is too large.");
             return;}
         String words = say(value);
         System.out.println();
         System.out.println(value + " in words is:");
         System.out.println(words);

     } catch (Exception e) {
         System.out.println("Unexpected error: " + e.getMessage());
     } finally {
         in.close();
     }
 }
 public static String say(long n) {
     if (n < 20) {
         return SMALL[(int) n];
     }

     if (n < 100) {
         long tensPart = n / 10;
         long onesPart = n % 10;
         if (onesPart == 0) return TENS[(int) tensPart];
         return TENS[(int) tensPart] + "-" + SMALL[(int) onesPart];
     }

     if (n < 1000) {
         long h = n / 100;
         long r = n % 100;
         if (r == 0) return SMALL[(int) h] + " hundred";
         return SMALL[(int) h] + " hundred " + say(r);
     }

     if (n < MILLION) {
         long t = n / THOUSAND;
         long r = n % THOUSAND;
         return joinWithScale(t, r, "thousand");
     }

     if (n < BILLION) {
         long m = n / MILLION;
         long r = n % MILLION;
         return joinWithScale(m, r, "million");
     }

     if (n < TRILLION) {
         long b = n / BILLION;
         long r = n % BILLION;
         return joinWithScale(b, r, "billion");
     }

     if (n < QUADRILLION) {
         long t = n / TRILLION;
         long r = n % TRILLION;
         return joinWithScale(t, r, "trillion");
     }

     if (n < QUINTILLION) {
         long q = n / QUADRILLION;
         long r = n % QUADRILLION;
         return joinWithScale(q, r, "quadrillion");
     }

     long qn = n / QUINTILLION;
     long r = n % QUINTILLION;
     return joinWithScale(qn, r, "quintillion");
 }
 private static String joinWithScale(long main, long rem, String scale) {
     if (rem == 0) return say(main) + " " + scale;
     return say(main) + " " + scale + " " + say(rem);
 }
}