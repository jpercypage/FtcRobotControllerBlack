package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;
@TeleOp(name ="TeleopMode", group = "Linear Opmode")
public class TeleopMode extends LinearOpMode{
    private ElapsedTime runtime = new ElapsedTime();
    private LaunchMotor launchMotor = null;
    private Intake ballCollector = null;
    private DriveManager driveSystem = null;
    private Gamepad gamepad;
    @Override
    public void runOpMode() {
        launchMotor = new LaunchMotor(hardwareMap, 6000);
        ballCollector = new Intake(hardwareMap, 67);
        driveSystem = new DriveManager(hardwareMap, gamepad1);
        telemetry.addData("Status", "Initialized"); telemetry.update();
        waitForStart();
        while (opModeIsActive()){
            driveSystem.driveManual();
            if(gamepad1.right_trigger == 1.0){
                launchMotor.toggleSpin(true);
            }
            if(gamepad1.right_trigger == 0.0){
                launchMotor.toggleSpin(false);
            }
            if(gamepad1.left_trigger == 0.0){
                ballCollector.toggle(false);
            }
            if(gamepad1.left_trigger == 1.0){
                ballCollector.toggle(true);
            }
            if(gamepad1.a == true){
                ballCollector.rotateServo(180);
            }
            if(gamepad1.b == true){
                ballCollector.rotateServo(0);
            }
        }
    }
}