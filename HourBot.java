import becker.robots.*;

public class HourBot extends NumberBot {

    private String hours; //instance variable for hours

    public HourBot(Robot rob, String hours) {
        super(rob); 
        this.hours = hours; //sets hours to the current hour given in RobotTask
    }

    @Override
    /**
     * displays the hour digits
     */
    public void display() {

        //for however many digits there are in hours
        for (int i = 0; i < hours.length(); i++) {

            //gets the digit in the position of i
            char digit = hours.charAt(i);

            //uses a switch to get the digit, and display it using the methods in Number Bot
            switch (digit) {

                case '0':
                    draw0();
                    break;

                case '1':
                    draw1();
                    break;

                case '2':
                    draw2();
                    break;

                case '3':
                    draw3();
                    break;

                case '4':
                    draw4();
                    break;

                case '5':
                    draw5();
                    break;

                case '6':
                    draw6();
                    break;

                case '7':
                    draw7();
                    break;

                case '8':
                    draw8();
                    break;

                case '9':
                    draw9();
                    break;
                }

            move(2); // space between digits
        }
    }
}