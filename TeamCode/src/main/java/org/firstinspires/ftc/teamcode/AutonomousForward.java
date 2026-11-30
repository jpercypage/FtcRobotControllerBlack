//package org.firstinspires.ftc.robotcontroller.external.samples;
package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;


@Autonomous(name="AutonomousForward", group="Linear OpMode")
public class AutonomousForward extends LinearOpMode {

    // Declare OpMode members for each of the 4 motors.
    private ElapsedTime runtime = new ElapsedTime();
    private DcMotor frontLeft = null;
    private DcMotor backLeft = null;
    private DcMotor frontRight = null;
    private DcMotor backRight = null;
    private LaunchMotor launchMotor = null;
    private Intake ballCollector = null;
    private DriveManager driveSystem = null;


    private Boolean ballScooper = false;

    @Override
    public void runOpMode() {
        //motor setup
        frontLeft = hardwareMap.get(DcMotor.class, "front_left_drive");
        frontRight = hardwareMap.get(DcMotor.class, "front_right_drive");
        backLeft = hardwareMap.get(DcMotor.class, "back_left_drive");
        backRight = hardwareMap.get(DcMotor.class, "back_right_drive");
        launchMotor = new LaunchMotor(hardwareMap, 2000);
        ballCollector = new Intake(hardwareMap, 67);
        driveSystem = new DriveManager(hardwareMap, gamepad1);


        frontLeft.setDirection(DcMotor.Direction.REVERSE);
        frontRight.setDirection(DcMotor.Direction.REVERSE);
        backLeft.setDirection(DcMotor.Direction.REVERSE);
        backRight.setDirection(DcMotor.Direction.REVERSE);



        telemetry.addData("Status", "Initialized"); telemetry.update();
        waitForStart();
        while (opModeIsActive()) {
            runtime.reset();
            while(runtime.seconds() < 30){
                telemetry.addData("Status", runtime.seconds()); telemetry.update();
                if(runtime.seconds() >  5 && runtime.seconds() < 5.2){
                    driveSystem.driveFor(true);
                }
                if(runtime.seconds() >  7 && runtime.seconds() < 7.2){
                    driveSystem.stopMotors();
                }
                if(runtime.seconds() > 10 && runtime.seconds() < 10.2){
                    driveSystem.rotateFor(true);
                }
                if(runtime.seconds() >  12 && runtime.seconds() < 12.2){
                    driveSystem.stopMotors();
                }
                if(runtime.seconds() > 15 && runtime.seconds() < 15.2){
                    driveSystem.rotateFor(false);
                }
                if(runtime.seconds() >  17 && runtime.seconds() < 17.2){
                    driveSystem.stopMotors();
                }
                if(runtime.seconds() > 20 && runtime.seconds() < 20.2){
                    driveSystem.driveFor(false);
                }
                if(runtime.seconds() >  22 && runtime.seconds() < 22.2){
                    driveSystem.stopMotors();
                }
            }
        }
    }










}
