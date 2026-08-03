# Time Display Robot

## Description

This project uses the **Becker Robots** library to create a robot system that displays the current time by placing yellow markers in the shape of digital numbers. Multiple robots work together, with each robot responsible for displaying a specific part of the time, such as the hours, minutes, or individual digits.

The project is built using **inheritance** and **polymorphism**, allowing each robot to share common functionality while performing its own specialized task when displaying the time.

## Files

* **RobotMain.java** – Starts the program and runs the robot task.
* **RobotTask.java** – Creates the world, initializes the robots, and coordinates the process of displaying the current time.
* **HourBot.java** – Responsible for displaying the hour portion of the current time.
* **MinuteBot.java** – Responsible for displaying the minute portion of the current time.
* **NumberBot.java** – Base robot class that contains the shared functionality for displaying numbers.
* **becker.jar** – The Becker Robots library required to run the project.

## Object-Oriented Design

The project demonstrates **inheritance** by having specialized robot classes inherit common movement and number-drawing behavior from the `NumberBot` class.

It also demonstrates **polymorphism** by allowing each robot to be treated as a `NumberBot` while executing its own implementation for displaying different parts of the time.

## Algorithm

1. Retrieve the current system time.
2. Separate the time into hours and minutes.
3. Create the required robots.
4. Move each robot to its assigned display position.
5. Place yellow markers to form the digits representing the current time.
6. Finish once the complete time has been displayed.

## Requirements

* Java
* **becker.jar** (Becker Robots library)
