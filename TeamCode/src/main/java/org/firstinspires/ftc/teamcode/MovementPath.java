
// stores movement commands for OdometryManager to run


package org.firstinspires.ftc.teamcode;

import java.util.ArrayList;
import java.util.Collections;


// create a MovementPath class by running
// private NameHere = new MovementPath ()
// optional perameter here: supply your own arrayList
// they look like this btw
// ArrayList<String> example = new ArrayList<>(List.of("item1", "item2", "item3"));


// this queue system looks like this:
//
//  (
//      [x, y, rotation, motorPower]
//      [0, 1, 0, 0.5],
//      [6, 9, 180, 0.69],
//      [-12, 4, 90, 0.2]
//
//  )
//


public class MovementPath {
    private ArrayList<double[]> coords;
    
    //constructor where data is aleady defined
    public MovementPath(ArrayList<double[]> selfSupplied) {
        this.coords = new ArrayList<>(selfSupplied);
    }
    //the constructor where you would supply data later
    public MovementPath() {
        this.coords = new ArrayList<double[]>();
    }
    
    // literally just adds coordinates to the queue
    public void add(double x, double y, double degrees, double motorPower){
        this.coords.add(new double[]{x, y, degrees, motorPower});
    }
    
    // getters
    // gets the length
    public int size() {
        return coords.size();
    }
    // gets an item from the ArrayList
    public double[] get(int index) {
        return coords.get(index);    
    }
    
    
}