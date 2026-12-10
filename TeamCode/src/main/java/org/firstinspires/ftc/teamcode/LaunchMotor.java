package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;


public class LaunchMotor {
    private ElapsedTime timer = new ElapsedTime();
    private DcMotorEx launchMotor = null;
    private boolean spinning = false;
    // the spin speed in encoder ticks per second
    private int spinTPS;
    
    // initializer with invert overload (allows opposite spin easily)
    LaunchMotor(HardwareMap hardwareMap, int spinTPS) {
        launchMotor = hardwareMap.get(DcMotorEx.class, "launch_motor");
        launchMotor.setDirection(DcMotorEx.Direction.FORWARD);
        this.spinTPS = spinTPS;
    }
    LaunchMotor(HardwareMap hardwareMap, int spinTPS, boolean invert) {
        launchMotor = hardwareMap.get(DcMotorEx.class, "launch_motor");
        // invert = true sets it to REVERSE
        launchMotor.setDirection(
            (invert) ? DcMotorEx.Direction.REVERSE : DcMotorEx.Direction.FORWARD
        );
        launchMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        this.spinTPS = spinTPS;
    }
    
    // helper function: updates the physical motor state with the object state
    private void updatePhysicalMotor() {
        if (spinning) {
            launchMotor.setVelocity(spinTPS);
        } else {
            launchMotor.setVelocity(0);
        }
    }
    
    // allows starting and stopping the motor
    public void toggleSpin(boolean isSpinning) {
        spinning = isSpinning;
        
        updatePhysicalMotor();
    }
    
    // spins for a set duration in seconds and then turns off
    public void spinFor(double seconds) {
        timer.reset();
        
        toggleSpin(true);
        if(timer.seconds() > seconds){
            toggleSpin(false);
        }
    }
    
    // allows speed overrides, instantly applies
    public void setSpeed(int spinTPS) {
        this.spinTPS = spinTPS;
        
        updatePhysicalMotor();
    }
}