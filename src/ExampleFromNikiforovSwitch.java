public class ExampleFromNikiforovSwitch {
    public static void main(String[] args) {
        NewSwnitch ns = new NewSwnitch();
        ns.setDayNumber(5);
        ns.Engine(ns.getDayNumber());
    }
}

class NewSwnitch {
    private int dayNumber;

    public void setDayNumber(int dayNumber) {
        this.dayNumber = dayNumber;
    }

    public int getDayNumber() {
        return dayNumber;
    }

    void Engine(int day) {
        switch (day) {
            case 1 ->
                System.out.println("Понедельник");

            case 2 ->
                System.out.println("Вторник");

            case 3 ->
                System.out.println("Среда");

            case 4 ->
                System.out.println("Четверг");

            case 5 ->
                System.out.println("Пятница");

            case 6 ->
                System.out.println("Суббота");

            case 7 ->
                System.out.println("Воскресенье");

            default ->
                System.out.println("Ошибка");
        }
    }
}
