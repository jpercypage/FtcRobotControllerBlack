
//[RETRIEVES ODOMETRY DATA]//
//[RUNS INSTRUCTIONS FROM MOVEMENTPATH OBJECTS]//

package org.firstinspires.ftc.teamcode;
import java.util.ArrayList;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import com.qualcomm.robotcore.hardware.DcMotor;
import java.util.Collections;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;


public class OdometryManager {
    private GoBildaPinpointDriver pinpoint = null;
    
    OdometryManager(HardwareMap hardwareMap){
        
        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "GIVE_THE_ODOMETRY_MODULE_A_NAME");
        
        //where is the dead center of the robot?
        pinpoint.setOffsets(0, 0, DistanceUnit.MM);
        
        //accuracy of encoders
        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        
        pinpoint.setEncoderDirections(
            
            GoBildaPinpointDriver.EncoderDirection.FORWARD,
            GoBildaPinpointDriver.EncoderDirection.FORWARD
            
        );
        //calibrate
        pinpoint.resetPosAndIMU();
        
    }
   
    //return degrees
    private double odometry_rotation(){
        
        pinpoint.update();
        Pose2D pos = pinpoint.getPosition();
        return pos.getHeading(AngleUnit.DEGREES);
        
    }
    //X pos in mm
    private double odometry_x(){
        
        pinpoint.update();
        Pose2D pos = pinpoint.getPosition();
        return pos.getX(DistanceUnit.MM);
        
    }
    //Y pos in mm
    private double odometry_y(){
        
        pinpoint.update();
        Pose2D pos = pinpoint.getPosition();
        return pos.getY(DistanceUnit.MM);
        
    }
    
    public void run(MovementPath instructions, DcMotor[] driveMotors){
        
        Boolean taskRunning;
        double x;
        double y;
        double rot;
        double pwr;
        
        double mmX;
        double mmY;
        double deg;
        
        DcMotor frontLeft = driveMotors[0];
        DcMotor backLeft = driveMotors[1];
        DcMotor frontRight = driveMotors[2];
        DcMotor backRight = driveMotors[4];
        
        frontLeft.setDirection(DcMotor.Direction.REVERSE);
        backLeft.setDirection(DcMotor.Direction.REVERSE);
        frontRight.setDirection(DcMotor.Direction.REVERSE);
        backRight.setDirection(DcMotor.Direction.REVERSE);
        
        taskRunning = false;
        
        for (int currentTask = 0; currentTask < instructions.size(); currentTask++) {
            
            if(!taskRunning){ 
                
            taskRunning = true;
                
            //from instruction
            x = instructions.get(currentTask)[0];
            y = instructions.get(currentTask)[1];
            rot = instructions.get(currentTask)[2];
            pwr = instructions.get(currentTask)[3]; 
                
            while(taskRunning){
            
            //ROTATION
            
            if(rot != 0){
            //https://math.stackexchange.com/questions/1366869/calculating-rotation-direction-between-two-angles
            double howMuchToTurn = rot - odometry_rotation();
            
            if(-180 < howMuchToTurn && howMuchToTurn <= 180){ }
            else if(howMuchToTurn > 180){ howMuchToTurn = howMuchToTurn - 360; }
            else if(howMuchToTurn <= -180){ howMuchToTurn = howMuchToTurn + 360; }
            
            
            // if and while it's negative or positive...
            //turn whatever direction
            if(odometry_rotation() > howMuchToTurn){
            while(odometry_rotation() > howMuchToTurn){
                    
                //turn right
                frontLeft.setPower(pwr);
                backLeft.setPower(pwr);
                frontRight.setPower(-pwr);
                backRight.setPower(-pwr);
                    
            }}
            else if(odometry_rotation() < howMuchToTurn){
            while(odometry_rotation() < howMuchToTurn){
                    
                //turn left
                frontLeft.setPower(-pwr);
                backLeft.setPower(-pwr);
                frontRight.setPower(pwr);
                backRight.setPower(pwr);
                    
            }}
            
            //stop when done
            frontLeft.setPower(0);
            backLeft.setPower(0);
            frontRight.setPower(0);
            backRight.setPower(0);
            
            
            }
            //ENDS rotation
                
            //MOVEMENT
            
            //if the target is right beside
            if(x != 0){
                
                if(x > odometry_x()){
                while(x > odometry_x()){
                    
                    //strafe right
                    frontLeft.setPower(-pwr);
                    backLeft.setPower(pwr);
                    frontRight.setPower(-pwr);
                    backRight.setPower(pwr);
                    
                }}
                
                else if(x < odometry_x()){
                while(x < odometry_x()){
                    
                    //strafe left
                    frontLeft.setPower(pwr);
                    backLeft.setPower(-pwr);
                    frontRight.setPower(pwr);
                    backRight.setPower(-pwr);
                    
                }}
                
                frontLeft.setPower(0);
                backLeft.setPower(0);
                frontRight.setPower(0);
                backRight.setPower(0);
        
            }
            
            //if the target is stright ahead
            if(y != 0){
                
                if(y > odometry_y()){
                while(y > odometry_y()){
                    
                    //drive forward
                    frontLeft.setPower(pwr);
                    backLeft.setPower(pwr);
                    frontRight.setPower(pwr);
                    backRight.setPower(pwr);
                    
                }}
                
                else if(y < odometry_y()){
                while(y < odometry_y()){
                    
                    //drive backward
                    frontLeft.setPower(-pwr);
                    backLeft.setPower(-pwr);
                    frontRight.setPower(-pwr);
                    backRight.setPower(-pwr);
                    
                }}
                
                frontLeft.setPower(0);
                backLeft.setPower(0);
                frontRight.setPower(0);
                backRight.setPower(0);
        
            }
            
            
            
            
            
            
            //TODO: somehow check if the target and current points are at a diagonal
            // then move diagonally
                
                
                
                taskRunning = false;
                //ENDS TASKRUNNING
            }}
            
            
        
        }
        
    }
    

    
    
    
}