import becker.robots.*;

public class MinuteBot extends NumberBot {

    private String mins; //instance variable for minutes

    public MinuteBot(Robot rob, String mins) {
        super(rob);
        this.mins = mins; //sets minutes to the current minute given in RobotTask
    }

    @Override
    /**
     * Method to display the current minute digits
     */
    public void display() {

        //for however many digits there are in minutes
        for (int i = 0; i < mins.length(); i++) {

            //gets the digit in the position of i
            char digit = mins.charAt(i);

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

            move(2); //spaces between the digits 
        }
    }
}