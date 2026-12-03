package ENUMS;

enum DaysOfTheWeek{
sunday,monday,tuesday,wednesday // conventionally , we need to have them in CAPITAL LETTER
}
public class EnumIntro {
    public static void main(String[] args) {
        DaysOfTheWeek day  = DaysOfTheWeek.monday;
        DaysOfTheWeek.values(); 
    }
    
}
