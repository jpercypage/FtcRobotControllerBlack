
//stores movement commands from DriveManager


package org.firstinspires.ftc.teamcode;

import java.util.Queue;


public class MovementPath {



    private float [] [] queue = {{},{}};

    //The constructor
    MovementPath(float [] [] instructions){

        this.queue = instructions;

    }


    public enum Task {

        SOMETHING,
        IDK_YET,
        PLACEHOLDER

    }

    public void addTask(Task task){




    }

    public void runQueue(){

        for (int i = 0; i < queue.length; i++) {



        }

    }




}