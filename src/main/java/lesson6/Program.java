package lesson6;


public class Program {

    public static void main(String[] args) {

        java.util.Date currentDate = new java.util.Date();
        System.out.println(currentDate);

        java.util.Date currentSqlDate = new java.util.Date(currentDate.getTime());
        System.out.println(currentSqlDate);
    }
}
