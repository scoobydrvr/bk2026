package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.dTerm;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.fTerm;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.iTerm;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.pTerm;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.rangeMax;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.rangeMin;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.tol;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.vMax;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.vMin;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class Shooter {
    private DcMotorEx shooter = null;
    private DcMotorEx shooter2 = null;
    private double velocity;

    //  Init method for the shooter hardware
    public void init(HardwareMap hwMap){
        shooter = hwMap.get(DcMotorEx.class,"shooter");
        shooter2 = hwMap.get(DcMotorEx.class, "shooter2");
        shooter.setDirection(DcMotor.Direction.REVERSE);
        shooter2.setDirection(DcMotor.Direction.FORWARD);
        shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(pTerm, iTerm, dTerm, fTerm));
        shooter2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(pTerm, iTerm, dTerm, fTerm));
    }

    //  Method to set the shooter spinning to a given velocity based on the range input
    //  Set velocity is returned for debugging purposes
    public double spinUp(double range){
        velocity = (range - rangeMin) * (vMax - vMin) / (rangeMax - rangeMin) + vMin;
        shooter.setVelocity(velocity);
        shooter2.setVelocity(velocity);
        return velocity;
    }

    //  Method to stop the shooter
    public void spinDown() {
        shooter.setVelocity(0);
        shooter2.setVelocity(0);
    }

    //  Method to get the current average velocity from the two shooters
    public double getVelocity() {
        double vel1 = shooter.getVelocity();
        double vel2 = shooter2.getVelocity();
        return (vel1 + vel2) / 2;
    }

    //  Method to determine if shooter is up to the speed assigned in spinUp
    //  This will return true if the current average velocity is within the percentage of "tol"
    public boolean isReady() {
        double currentVel = getVelocity();
        //  Supposedly this will replace an if(....) return true else return false statement...
        return currentVel > (velocity * (1 - tol)) && currentVel < (velocity * (1 + tol));
    }

    //  Method to shoot in the given order
    //  Needs the selector and kicker objects from the main program
    public void shoot(Selector selector, Kicker kicker, int shootOrder) {
        if (shootOrder == 21) {
            selector.setPosition(Selector.states.SHOOT_1);
            while(!selector.isReady());
            while(!isReady());
            kicker.kick();
            selector.setPosition(Selector.states.SHOOT_2);
            while(!selector.isReady());
            while(!isReady());
            kicker.kick();
            selector.setPosition(Selector.states.SHOOT_3);
            while(!selector.isReady());
            while(!isReady());
            kicker.kick();
        }
        else if (shootOrder == 22) {
            selector.setPosition(Selector.states.SHOOT_3);
            while(!selector.isReady());
            while(!isReady());
            kicker.kick();
            selector.setPosition(Selector.states.SHOOT_1);
            while(!selector.isReady());
            while(!isReady());
            kicker.kick();
            selector.setPosition(Selector.states.SHOOT_2);
            while(!selector.isReady());
            while(!isReady());
            kicker.kick();
        }
        else if (shootOrder == 23) {
            selector.setPosition(Selector.states.SHOOT_3);
            while(!selector.isReady());
            while(!isReady());
            kicker.kick();
            selector.setPosition(Selector.states.SHOOT_2);
            while(!selector.isReady());
            while(!isReady());
            kicker.kick();
            selector.setPosition(Selector.states.SHOOT_1);
            while(!selector.isReady());
            while(!isReady());
            kicker.kick();
        }
    }
}