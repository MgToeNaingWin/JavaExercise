import java.util.Scanner;

public class Ch4Clock {
    private int hours;
    private int minutes;
    private int seconds;

    
    public Ch4Clock(int hours, int minutes, int seconds) {
        setClock(hours, minutes, seconds);
    }

    
    public void setClock(int hours, int minutes, int seconds) {
        if (time(hours, minutes, seconds)) {
            this.hours = hours;
            this.minutes = minutes;
            this.seconds = seconds;
        } else {
            System.out.println("Invalid time input. Please provide valid hours, minutes, and seconds.");
        }
    }

   
    public void inputTime() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter hours: ");
        int hours = scanner.nextInt();

        System.out.print("Enter minutes: ");
        int minutes = scanner.nextInt();

        System.out.print("Enter seconds: ");
        int seconds = scanner.nextInt();

        setClock(hours, minutes, seconds);
    }


    public void displayTime(int mode) {
        switch (mode) {
            case 1:
                System.out.printf("%02d:%02d:%02d\n", hours, minutes, seconds);
                break;
            case 2:
                String period = (hours < 12) ? "AM" : "PM";
                int displayHours = (hours > 12) ? hours - 12 : hours;
                System.out.printf("%02d:%02d %s\n", displayHours, minutes, period);
                break;
            default:
                System.out.println("Invalid mode. Please provide a valid mode (1 or 2).");
        }
    }

    private boolean time(int hours, int minutes, int seconds) {
        return (hours >= 0 && hours < 24 && minutes >= 0 && minutes < 60 && seconds >= 0 && seconds < 60);
    }

    public static void main(String[] args) {
        Ch4Clock clock = new Ch4Clock(23, 59, 00);
        clock.displayTime(1);

        clock.inputTime();
        clock.displayTime(2);
    }
}
