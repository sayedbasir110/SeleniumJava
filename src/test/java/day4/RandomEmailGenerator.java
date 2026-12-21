package day4;

import java.util.Random;

public class RandomEmailGenerator {
    public static String randomEmailGenerator(String firstName,String lastName){
        Random random=new Random();
        return firstName.toLowerCase()+lastName.toLowerCase()+random.nextInt(10000)+"@gmail.com";
    }

}
