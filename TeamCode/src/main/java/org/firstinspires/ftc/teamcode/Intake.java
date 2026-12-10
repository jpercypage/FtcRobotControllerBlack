package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.ServoImplEx;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PwmControl;

public class Intake {
    
    private ElapsedTime timer = new ElapsedTime();
    private DcMotor ballScooper = null;
    private ServoImplEx servo = null;
    private double servoRotation = 0;
    private boolean active = false;
    private int spinTPS;
    
    // initializer
    Intake(HardwareMap hardwareMap, int spinTPS) {
        ballScooper = hardwareMap.get(DcMotorEx.class, "intake_motor");
        ballScooper.setDirection(DcMotor.Direction.FORWARD);
        
        servo = hardwareMap.get(ServoImplEx.class, "servo");
        servo.setPwmEnable();
        servo.setPwmRange(new PwmControl.PwmRange(500,2500));
        
        this.spinTPS = spinTPS;
    }
    
    // all the intake's use case really has, is to be either on or off
    public void toggle(boolean active) {
        
        int activate = ((active) ? 1 : 0);// the thing that actually toggles it
        
        if(activate == 1){ ballScooper.setPower(spinTPS); }
        else{ ballScooper.setPower(0); }
    }
    
    // rotate the servo 90 degrees
    public void rotateServo(int degree) {
        servoRotation = degree;
        servo.setPosition(servoRotation / 360);
    }
}