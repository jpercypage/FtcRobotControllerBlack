//package org.firstinspires.ftc.robotcontroller.external.samples;
package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import java.util.ArrayList;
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
    private LaunchMotor launchMotor = null;
    private Intake ballCollector = null;
    private DriveManager driveSystem = null;
    
    private MovementPath movementPath = null;
    private OdometryManager odometryManager = null;
    
    private Boolean ballScooper = false;

    @Override
    public void runOpMode() {
        //motor setup
        launchMotor = new LaunchMotor(hardwareMap, 2000);
        ballCollector = new Intake(hardwareMap, 67);
        driveSystem = new DriveManager(hardwareMap, gamepad1);

        // initialize the path and odometry
        movementPath = new MovementPath();
        movementPath.add(0, 0, 0, 0);
        movementPath.add(0, 1, 0, 0.2);
        odometryManager = new OdometryManager(hardwareMap);

        telemetry.addData("Status", "Initialized"); telemetry.update();
        waitForStart();
        odometryManager.run(movementPath, driveSystem.getMotors());
    }
    
    
    
    
    
    
    
    
    

}
