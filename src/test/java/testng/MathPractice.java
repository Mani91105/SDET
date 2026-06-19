package testng;

import org.testng.annotations.Test;

public class MathPractice {
    @Test
    public void additionTc(){
        System.out.println("Sum is : "+add(10,20));
    }
    public static int add(int i,int j){
        return i+j;
    }
}
