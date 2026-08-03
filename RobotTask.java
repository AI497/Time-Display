import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import becker.robots.*;

public class RobotTask {

    //robot movements for creating a colon in the middle, to seperate hours and minutes
    public void colon(Robot rob){

        rob.turnLeft();
        rob.move();
        rob.putThing();
        rob.move();
        rob.move();
        rob.putThing();
        rob.turnLeft();
        rob.turnLeft();
        rob.move();
        rob.move();
        rob.move();
        rob.turnLeft();
        rob.move();
        rob.move();

    }

    public void run(){

        City waterloo = new City(10,15);
        Robot rob = new Robot(waterloo, 6,0,Direction.EAST,100000);

        LocalTime myTime = LocalTime.now(); //get the local time
		System.out.println(myTime);
		DateTimeFormatter myTimeFormatted = DateTimeFormatter.ofPattern("HH:mm"); //the formate we want for our time is hours and minutes
		String formattedTime = myTime.format(myTimeFormatted); //formats the current time with the formate we want
    	
		String[] time = formattedTime.split(":"); //splits the formatted time into two parts
		String hours = time[0]; //the first part is hours
		String mins = time[1]; //the second part is minutes

        NumberBot hourBot = new HourBot(rob, hours); //initalizes the HourBot for the current hour
        NumberBot minuteBot = new MinuteBot(rob, mins); //initalizing the MinuteBot for the current minute


        //displays the time
        hourBot.display();
        colon(rob);
        minuteBot.display();


    }

}
