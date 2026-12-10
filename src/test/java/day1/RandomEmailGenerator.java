package day1;

import java.util.Random;

public class RandomEmailGenerator {
    static void main() {
        String characters="abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random=new Random();
        StringBuilder username= new StringBuilder(10);
        while (username.length()<10){
            username.append(characters.charAt(random.nextInt(0,characters.length())));
        }
        String[] domains={"@gmail.com","@outlook.com","@yahoo.com"};

        String randomEmail=username+domains[random.nextInt(0,3)];
        System.out.println(randomEmail);


    }
}
