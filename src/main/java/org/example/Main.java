package org.example;


import java.util.Stack;

public class Main {
    public static void main(String[] args) {

    }
    public static boolean checkForPalindrome(String text){
        text = text.toLowerCase();
        text = text.replaceAll("[^a-zA-Z]", "");
        Stack<Character> stack = new Stack<>();
        for (int i=0; i<text.length(); i++){
            stack.push(text.charAt(i));
        }
        String reversed = "";
        while(!stack.empty()){
            reversed += stack.pop();
        }
        return text.equals(reversed);
    }

    public static String convertDecimalToBinary(int number){
        Stack<Integer> binaryStack = new Stack<>();
        while(number > 0){
            int remainder = number % 2;
            binaryStack.push(remainder);
            number = number / 2;
        }
        String binary = "";
        while(!binaryStack.empty()){
            binary += binaryStack.pop();
        }
        return binary;
    }
}