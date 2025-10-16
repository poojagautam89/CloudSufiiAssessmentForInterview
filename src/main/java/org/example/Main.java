package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Parent-Child Method Calling Example ===");
        
        // Child class का object बनाना
        Child child = new Child(170, 65);
        
        // Child class का method call करना (जो parent method भी call करता है)
        child.say();
        
        System.out.println("\n---");
        
        // सिर्फ parent method call करना
        child.callParentMethod();
        
        System.out.println("\n=== End of Example ===");
        
        // Previous examples (commented out)
//        for(int i=1;i<=10;i++){
//            System.out.println(i);
//        }
//        List<Integer> ls=Arrays.asList(1,2,3,4,5,6,7,8,9);
//       List<Integer>oddNumber= ls.stream().filter(n->n%2!=0).collect(Collectors.toList());
//        System.out.println(oddNumber);

//        List<Integer> ls=Arrays.asList(10,50,60,70,20);
//        int max=0;
//        for(Integer num:ls){
//            if(num>max){
//                max=num;
//            }
//        }
//        System.out.println("largest number is "+max);
    }
}