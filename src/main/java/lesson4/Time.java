package lesson4;

public class Time {

    String asString(int hour) {
        if(hour > 24 || hour < 0) {
            return "Invalid data!";
        }
        else if(hour > 21 || hour < 6) {
            return "Good night!";
        }
        else if(hour >=15) {
            return "Good evening!";
        }
        else if(hour >= 11) {
            return "Good afternoon!";
        }
        else {
            return "Good morning!";
        }


    }
    void printClock(int hour2) {
        if(hour2 > 24 || hour2 < 0) {
            return;
        }
        else if(hour2 > 21 || hour2 < 6) {
            System.out.println("Good night!");
        }
        if(hour2 >= 15) {
            System.out.println("Good evening!");
        }
        else if(hour2 >= 11) {
            System.out.println("Good afternoon!");
        }
        else {
            System.out.println("Good morning!");
        }
    }
}
