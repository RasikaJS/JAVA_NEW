package JavaLearn;

import java.util.Scanner;

public class StringVowelConsonant {
    public static void main(String[] args) {
        System.out.println(" Enter the string:");
        Scanner sc = new Scanner(System.in);
        String sentence= sc.next();

        if(sentence.length()==0){
            System.out.println("String is empty");
        }else {
            char ch= Character.toLowerCase(sentence.charAt(0));
            if(!Character.isLetter(ch)){
                System.out.println("It is not lettter");
            }else if
            (ch== 'a'|| ch=='e' || ch=='i' || ch =='o'|| ch=='u' ){
                System.out.println( ch+ " is vowel. ");
            }
            else{
                System.out.println(ch+ "is consonant " );
            }
        }
    }
}
