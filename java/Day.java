//public package java;

class Enumm2 {
    public static void main(String[] args) {
        Day today = Day.SATURDAY;
        if(today == Day.SATURDAY){
            System.out.println("Almost Weekend!");
        }
    }
}

public enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}