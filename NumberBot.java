import becker.robots.*;

public abstract class NumberBot {

    Robot rob;

    public NumberBot(Robot rob) {
        this.rob = rob;
    }

    //creates abstract method that each subclasses HourBot and MinuteBot can change on their own.
    public abstract void display();

    /**
     * method to move the robot x many times
     * @param x int that represents how many times the robot will move
     */
    public void move(int x){ 

        //for x times, move
        for (int i = 0; i < x; i++){
            rob.move();
        }

    }

    /**
     * method to turn right
     */
    public void turnRight(){
        //1 right = 3 lefts
        rob.turnLeft();
        rob.turnLeft();
        rob.turnLeft();
    }

    /**
     * Method to turn around in direction
     */
    public void turnAround(){
        rob.turnLeft();
        rob.turnLeft();
    }

    /**
     * Method that allows the robot to move x number of times, and after each move, drop a thing
     * @param num
     */
    public void moveandDrop(int num){

        //for num amount of times, put thing, and then move
        for (int i = 0; i < num; i++){
            rob.putThing();
            rob.move();
        }

    }

    /**
     * Method to draw the number 0
     */
    public void draw0() {

        rob.turnLeft();
        moveandDrop(4);
        turnRight();
        moveandDrop(2);
        turnRight();
        moveandDrop(4);
        turnRight();
        moveandDrop(2);
        turnAround();
        move(2);

    }

    /**
     * Method to draw the number 1
     */
    public void draw1() {

        move(1);
        rob.turnLeft();
        moveandDrop(4);
        rob.putThing();
        turnAround();
        move(4);
        rob.turnLeft();

    }

    /**
     * Method to draw the number 2
     */
    public void draw2() {

        rob.turnLeft();
        move(4);
        turnRight();
        moveandDrop(2);
        turnRight();
        moveandDrop(2);
        turnRight();
        moveandDrop(2);
        rob.turnLeft();
        moveandDrop(2);
        rob.turnLeft();
        moveandDrop(2);
        rob.putThing();

    }

    /**
     * Method to draw the number 3
     */
    public void draw3() {

        moveandDrop(2);
        rob.turnLeft();
        moveandDrop(2);
        rob.turnLeft();
        moveandDrop(2);
        rob.putThing();
        turnAround();
        move(2);
        rob.turnLeft();
        moveandDrop(2);
        rob.turnLeft();
        moveandDrop(2);
        rob.putThing();
        rob.turnLeft();
        move(4);
        rob.turnLeft();
        move(2);

    }

    /**
     * Method to draw the number 4
     */
    public void draw4() {

        rob.turnLeft();
        move(4);
        turnAround();
        moveandDrop(2);
        rob.turnLeft();
        moveandDrop(2);
        rob.turnLeft();
        move(2);
        turnAround();
        moveandDrop(4);
        rob.putThing();
        rob.turnLeft();

    }

    /**
     * Method to draw the number 5
     */
    public void draw5() {

        moveandDrop(2);
        rob.turnLeft();
        moveandDrop(2);
        rob.turnLeft();
        moveandDrop(2);
        turnRight();
        moveandDrop(2);
        turnRight();
        moveandDrop(2);
        rob.putThing();
        turnRight();
        move(4);
        rob.turnLeft();

    }

    /**
     * Method to draw the number 6
     */
    public void draw6() {

        rob.turnLeft();
        move(4);
        turnAround();
        moveandDrop(4);
        rob.turnLeft();
        moveandDrop(1);
        rob.turnLeft();
        rob.putThing();
        move(2);
        rob.putThing();
        move(2);
        rob.putThing();
        turnRight();
        rob.move();
        turnRight();
        rob.putThing();
        move(2);
        moveandDrop(2);
        rob.putThing();
        rob.turnLeft();

    }

    /**
     * Method to draw the number 7
     */
    public void draw7() {

        rob.turnLeft();
        move(4);
        turnRight();
        moveandDrop(2);
        turnRight();
        moveandDrop(4);
        rob.putThing();
        rob.turnLeft();

    }

    /**
     * Method to draw the number 8
     */
    public void draw8() {

        rob.turnLeft();
        move(4);
        turnAround();
        moveandDrop(4);
        rob.putThing();
        rob.turnLeft();
        rob.move();
        rob.putThing();
        rob.turnLeft();
        move(2);
        rob.putThing();
        move(2);
        rob.putThing();
        turnRight();
        rob.move();
        turnRight();
        moveandDrop(4);
        rob.putThing();
        rob.turnLeft();

    }

    /**
     * Method to draw the number 9
     */
    public void draw9() {

        rob.turnLeft();
        rob.putThing();
        move(2);
        moveandDrop(2);
        rob.putThing();
        turnRight();
        move(1);
        turnRight();
        rob.putThing();
        move(2);
        rob.putThing();
        move(2);
        rob.putThing();
        rob.turnLeft();
        rob.move();
        rob.turnLeft();
        moveandDrop(4);
        rob.putThing();
        turnAround();
        move(4);
        rob.turnLeft();

    }

}