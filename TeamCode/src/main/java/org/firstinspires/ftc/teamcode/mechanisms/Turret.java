package org.firstinspires.ftc.teamcode.mechanisms;

import static com.qualcomm.robotcore.hardware.DcMotor.RunMode.RUN_TO_POSITION;
import static com.qualcomm.robotcore.hardware.DcMotor.RunMode.STOP_AND_RESET_ENCODER;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.blueMaxCCWTics;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.blueMaxCWTics;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.blueTargetPose;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.redMaxCCWTics;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.redMaxCWTics;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.redTargetPose;

import android.annotation.SuppressLint;

import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.TouchSensor;


public class Turret {
    private DcMotorEx turret = null;
    private TouchSensor leftTouch = null;
    private TouchSensor rightTouch = null;
    private double originalAngle, targetAngle = 0;
    int tics = 0;

    public void init(HardwareMap hwMap) {
        turret = hwMap.get(DcMotorEx.class, "turret");
        leftTouch = hwMap.get(TouchSensor.class,"leftTouch");
        rightTouch = hwMap.get(TouchSensor.class, "rightTouch");

        turret.setPower(0);
        turret.setDirection(DcMotorEx.Direction.REVERSE);
        turret.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        turret.setPositionPIDFCoefficients(15);
        turret.setMode(STOP_AND_RESET_ENCODER);
        turret.setTargetPosition(0);
        turret.setMode(RUN_TO_POSITION);
        turret.setPower(1);
    }

    public void aim(Limelight limelight, int teamId) {
        tics = limelight.getTicksCorrectionById(teamId);
        if(tics != 5553) {
            if(!turret.isBusy()) {
                turret.setMode(STOP_AND_RESET_ENCODER);
                turret.setTargetPosition(tics);
                turret.setMode(RUN_TO_POSITION);
                turret.setPower(1);
            }else{
                turret.setTargetPosition(tics);
            }
        }
    }

    @SuppressLint("DefaultLocale")
    public String aimTrig(Pose pose, int teamId){
        //  theta is measured off the horizontal in number of degrees
        double botAngle, theta, moveAngle, deltaX, deltaY, range;
        int maxCCWTics, maxCWTics;
        String message = "";

        //  Blue team
        if(teamId == 20) {
            deltaX = pose.getX() - blueTargetPose.getX();
            deltaY = blueTargetPose.getY() - pose.getY();
            maxCCWTics = blueMaxCCWTics;
            maxCWTics = blueMaxCWTics;
        }
        //  Red team
        else if(teamId == 24){
            deltaX = redTargetPose.getX() - pose.getX();
            deltaY = redTargetPose.getY() - pose.getY();
            maxCCWTics = redMaxCCWTics;
            maxCWTics = redMaxCWTics;
        }
        else {
            return "NO TEAM FOUND";
        }

        //  Check if on left turret limit
        if(leftTouch.isPressed())
        {
            turret.setPower(0);
            turret.setTargetPosition(maxCCWTics);
        }
        //  Check if on right turret limit
        if(rightTouch.isPressed())
        {
            turret.setPower(0);
            turret.setTargetPosition(maxCWTics);
        }

        botAngle = Math.abs(Math.toDegrees(pose.getHeading()));
        theta = Math.toDegrees(Math.atan(deltaY / deltaX));
        message = String.format("botAngle: %.3f", botAngle) + "\n";
        message += String.format("originalAngle: %.3f", originalAngle) + "\n";
        message += String.format("deltaX: %.3f", deltaX) + "\n";
        message += String.format("detlaY: %.3f", deltaY) + "\n";
        message += String.format("theta: %.3f", theta) + "\n";
        //  Blue team
        if(teamId == 20) {
            targetAngle = 180 - theta;
            moveAngle = originalAngle - targetAngle + (botAngle - 180);
        }
        //  Red team
        else if(teamId == 24){
            targetAngle = theta;
            moveAngle = originalAngle - targetAngle - botAngle;
        }
        else {
            return "NO TEAM FOUND";
        }
        tics = (int) (moveAngle * 8.37);
        message += String.format("targetAngle: %.3f", targetAngle) + "\n";
        message += String.format("moveAngle: %.3f", moveAngle) + "\n";
        message += "tics: " + tics + "\n";
        //  Protect our bot by limiting the max range of the turret
        if(tics < maxCCWTics) {
            turret.setTargetPosition(blueMaxCCWTics);
        }
        else if(tics > maxCWTics) {
            turret.setTargetPosition(blueMaxCWTics);
        }
        else {
            turret.setTargetPosition(tics);
        }
        range = deltaX / Math.cos(Math.toRadians(theta));
        message += String.format("range: %.3f", range);
        return message;
    }

    public void setOriginalAngle(double angle) {
        originalAngle = angle;
    }
}