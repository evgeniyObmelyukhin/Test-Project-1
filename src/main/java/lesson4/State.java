package lesson4;

public class State {

    String value = defaultValue();

    {
        System.out.println("Initialization block. Old value: " + value);
        value = "Initialization";
    }

    State() {
        System.out.println("Constructor block. Old value: " + value);
        value = "Constructor";
    }

    String defaultValue() {
        System.out.println("Default value: " + value);
        return "Default";
    }


}
