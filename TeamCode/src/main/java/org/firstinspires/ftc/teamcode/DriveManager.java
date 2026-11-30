package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.ServoImplEx;
import com.qualcomm.robotcore.hardware.PwmControl;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Gamepad;


public class DriveManager {
    private ElapsedTime timer = new ElapsedTime();
    private Gamepad gamepad;
    // drive motors are stored in this class, not in the opmode
    private DcMotor frontLeftDrive = null;
    private DcMotor backLeftDrive = null;
    private DcMotor frontRightDrive = null;
    private DcMotor backRightDrive = null;


    // initializer
    DriveManager(HardwareMap hardwareMap, Gamepad gamepad) {
        // store data
        this.gamepad = gamepad;

        // initialize motors
        frontLeftDrive = hardwareMap.get(DcMotor.class, "front_left_drive");
        backLeftDrive = hardwareMap.get(DcMotor.class, "back_left_drive");
        frontRightDrive = hardwareMap.get(DcMotor.class, "front_right_drive");
        backRightDrive = hardwareMap.get(DcMotor.class, "back_right_drive");

        // set their directions
        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotor.Direction.REVERSE);
        backRightDrive.setDirection(DcMotor.Direction.REVERSE);
    }

    // drives to a specified coordinate
    // public void driveTo(double x, double y) {
    //     // calculate the unit distance to coords
    //     double dx = x - coordX;
    //     double dy = y - coordY;

    //     // turn it into vectors and then powers
    //     double axial = -dy;
    //     double lateral = dx;
    //     double frontLeftPower = axial + lateral;
    //     double frontRightPower = axial - lateral;
    //     double backLeftPower = axial - lateral;
    //     double backRightPower = axial + lateral;

    //     // normalize all powers
    //     double max = Math.max(Math.abs(frontLeftPower), Math.abs(frontRightPower));
    //     max = Math.max(max, Math.abs(backLeftPower));
    //     max = Math.max(max, Math.abs(backRightPower));
    //     // the highest power must be 1
    //     frontLeftPower  /= max;
    //     frontRightPower /= max;
    //     backLeftPower   /= max;
    //     backRightPower  /= max;

    // }

    /**
     * drives the robot forward for a specified amount of tps and seconds
     */
    public void driveFor(boolean direction) {

        // go
        frontLeftDrive.setPower((direction) ? 1 : -1);
        backLeftDrive.setPower((direction) ? 1 : -1);
        frontRightDrive.setPower((direction) ? 1 : -1);
        backRightDrive.setPower((direction) ? 1 : -1);


    }
    public void stopMotors() {

        frontLeftDrive.setPower(0);
        backLeftDrive.setPower(0);
        frontRightDrive.setPower(0);
        backRightDrive.setPower(0);


    }

    // rotate the robot for a certain amount of seconds
    public void rotateFor(boolean rightwards) {


        // ternaries help set the powers to opposite wats
        frontLeftDrive.setPower((rightwards) ? 1 : -1);
        backLeftDrive.setPower((rightwards) ? 1 : -1);
        frontRightDrive.setPower((rightwards) ? -1 : 1);
        backRightDrive.setPower((rightwards) ? -1 : 10);

    }

    // drives the robot using gamepad inputs
    public void driveManual() {
        double max;

        // use gamepad input to calculate vectors
        double axial   = -gamepad.left_stick_y;
        double lateral = -gamepad.left_stick_x;
        double yaw     =  gamepad.right_stick_x;

        // combine vectors to calculate power for each wheel
        double frontLeftPower  = axial + lateral + yaw;
        double frontRightPower = axial - lateral - yaw;
        double backLeftPower   = axial - lateral + yaw;
        double backRightPower  = axial + lateral - yaw;

        // normalize all powers relative to the highest one
        max = Math.max(Math.abs(frontLeftPower), Math.abs(frontRightPower));
        max = Math.max(max, Math.abs(backLeftPower));
        max = Math.max(max, Math.abs(backRightPower));
        if (max > 1.0) {
            frontLeftPower  /= max;
            frontRightPower /= max;
            backLeftPower   /= max;
            backRightPower  /= max;
        }

        // send power to motors
        frontLeftDrive.setPower(frontLeftPower);
        frontRightDrive.setPower(frontRightPower);
        backLeftDrive.setPower(backLeftPower);
        backRightDrive.setPower(backRightPower);
    }
}