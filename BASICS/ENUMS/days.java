package BASICS.ENUMS;

public enum days {
    SUNDAY(1) , MONDAY (2) , TUESDAY(3);

    private final int dayNumber;
    days(int dayNumber)
    {
        this.dayNumber = dayNumber;
    }
    public int getDayNumber(){
        return this.dayNumber;
    }

}
