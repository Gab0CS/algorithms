package com.algorithms;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class stringParser {
    
    // Giving this input as string [1,3,2,4,[4,[2,8],2,3],2,7]
    // return the real structure

    public static List<Object> parse(String input) { // List of object, because we don't know how deep can be the data structure
        //The stack would be used to remember paren lists
        Stack<List<Object>> stack = new Stack<>();
        //Curent list where we are inserting
        List<Object> currentList = null;
        //To build numbers of more than one digit
        StringBuilder numberBuffer = new StringBuilder();

        //Principal loop
        for (char c : input.toCharArray()) {

            //First case, if we found [, that means a new list begins
            if (c == '[') {
                //So we start a new list
                List<Object> newList = new ArrayList<>();


                //If the current list is not null (As we initialize it) this means we are inside another list
                if (currentList != null) {    
                    //We are going to save the actual list to the stack (The parent)
                    stack.push(currentList);
                    //And to the current list, the new list we begin to fill
                    currentList.add(newList);
                }
                //Now the actual list is the new list
                currentList = newList;
            }

            //If we found a number
            else if (Character.isDigit(c)) {
                //The digit we found we are going to start building the number
                numberBuffer.append(c);
            }

            //Case for , or ]; this means a number has ended
            else if (c == ',' || c == ']') {

                //If there's a number at the buffer
                if (numberBuffer.length() > 0) {
                    //Build the number
                    currentList.add(Integer.parseInt(numberBuffer.toString()));
                    //Clean the buffer
                    numberBuffer.setLength(0);
                }
                //Case if we are closing a list, means we end a sublist
                if (c == ']' && !stack.isEmpty()) {
                    //Then we are going to return the parent list
                    currentList = stack.pop();
                }
            }
        }

        //final return of currentList
        return currentList;
    }
}
