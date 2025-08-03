package org.example;

import java.util.*;
import java.util.function.BiPredicate;
import java.util.regex.Pattern;

public class MobileKeyPadApp {
    private static final Pattern pattern = Pattern.compile("^\\d{4}$");
    private static final List<String> wordList = List.of(
            "home",
            "rise",
            "exit",
            "list",
            "nine",
            "game",
            "cool",
            "calm",
            "tree",
            "face"
    );

    private static final Map<Character, String> keyPadMap =  Map.of(
            '2', "abc",
            '3', "def",
            '4', "ghi",
            '5', "jkl",
            '6', "mno",
            '7', "pqrs",
            '8', "tuv",
            '9', "wxyz"
    );

    /**
     * @param input
     * @return
     */
    public static boolean validateInput(String input) {
        return input != null && pattern.matcher(input).matches();
    }

    /**
     *
     * @param input
     * @return
     */
    public static String findMatchingWord(String input) {
       if(input.contains("0") || input.contains("1"))
           return "";

        BiPredicate<String, String> testWordMatch = (word, inputString) -> {
//            var range = IntStream.range(0,4);
//            return range.allMatch(i -> keyPadMap.get(inputString.charAt(i)).contains(String.valueOf(word.charAt(i))));
            for (int i=0; i<4 ; i++) {
                var charFromWord = word.charAt(i);
                var keyPadChars = keyPadMap.get(inputString.charAt(i));
                //if (!keyPadChars.contains(String.valueOf(charFromWord)))
                if (keyPadChars.indexOf(charFromWord) < 0)
                    return false;
            }
            return true;
        };

        return wordList.stream()
                .filter(w -> testWordMatch.test(w, input))
                .findFirst().orElse("");
    }

    public static void main(String[] args) {
        System.out.println("Welcome to mobile key pad app. Enter 4 digits or else press 'z' to exit");
        try(var sc = new Scanner(System.in)) {
            System.out.print("Input: ");
            while (sc.hasNextLine()) {
                var inputString = sc.nextLine();
                if("z".equalsIgnoreCase(inputString))
                    break;
                if (validateInput(inputString)) {
                    var result = findMatchingWord(inputString);
                    System.out.println("Output: "+result);
                } else {
                    System.out.println("Invalid input.");
                }
                System.out.print("Input: ");
            }
        }
    }
}