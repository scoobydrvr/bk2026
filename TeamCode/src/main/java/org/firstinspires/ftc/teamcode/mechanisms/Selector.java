package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.baseDelay;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.intake1;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.intake2;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.intake3;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.shoot1;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.shoot2;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.shoot3;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;


public class Selector {
    public enum states {
        SHOOT_1,
        SHOOT_2,
        SHOOT_3,
        INTAKE_1,
        INTAKE_2,
        INTAKE_3
    }
    private states shootStartState, shootEndState, inStartState, inEndState;
    private states selectorState = states.SHOOT_1;
    private Servo selector = null;
    private long selectDelay;
    private long sleepTime;
    private int shootOrder;

    //  Init method for the selector
    public void init(HardwareMap hwMap){
        selector = hwMap.get(Servo.class, "selector");
    }

    public boolean isReady() {
        //  Another one of those Android-Studio-suggested changes I'm not smart enough to use
        //  Replaces if-else statement
        return System.currentTimeMillis() - sleepTime >= selectDelay;
    }
    public states getSelectorState() {
        return selectorState;
    }
    public states getShootStartState() {
        return shootStartState;
    }
    public states getEndState() {
        return shootEndState;
    }

    public boolean setStart(states pos, int shootOrder){
        this.shootOrder = shootOrder;
        this.shootStartState = pos;
        switch (shootOrder) {
            case 21:
                this.shootEndState = states.SHOOT_3;
                break;
            case 22:
                this.shootEndState = states.SHOOT_2;
                break;
            case 23:
                this.shootEndState = states.SHOOT_1;
                break;
        }
        switch (pos) {
            case SHOOT_1:
                return setPosition(states.SHOOT_1);
            case SHOOT_2:
                return setPosition(states.SHOOT_2);
            case SHOOT_3:
                return setPosition(states.SHOOT_3);
            default:
                return false;
        }
    }

    public void nextPos() {
        switch (shootOrder) {
            case 21:
                switch (selectorState) {
                    case SHOOT_1:
                        setPosition(states.SHOOT_2);
                        break;
                    case SHOOT_2:
                        setPosition(states.SHOOT_3);
                        break;
                    case SHOOT_3:
                        setPosition(states.SHOOT_1);
                        break;
                }
                break;
            case 22:
                switch (selectorState) {
                    case SHOOT_3:
                        setPosition(states.SHOOT_1);
                        break;
                    case SHOOT_1:
                        setPosition(states.SHOOT_2);
                        break;
                    case SHOOT_2:
                        setPosition(states.SHOOT_3);
                        break;
                }
                break;
            case 23:
                switch (selectorState) {
                    case SHOOT_3:
                        setPosition(states.SHOOT_2);
                        break;
                    case SHOOT_2:
                        setPosition(states.SHOOT_1);
                        break;
                    case SHOOT_1:
                        setPosition(states.SHOOT_3);
                        break;
                }
                break;
        }
    }

    //  Set method for selector
    //  Returns true for valid values, false for others
    public boolean setPosition(states pos){
        switch(pos) {
            case SHOOT_1:
                setDelay(states.SHOOT_1);
                selector.setPosition(shoot1);
                sleepTime = System.currentTimeMillis();
                selectorState = states.SHOOT_1;
                return true;
            case SHOOT_2:
                setDelay(states.SHOOT_2);
                selector.setPosition(shoot2);
                sleepTime = System.currentTimeMillis();
                selectorState = states.SHOOT_2;
                return true;
            case SHOOT_3:
                setDelay(states.SHOOT_3);
                selector.setPosition(shoot3);
                sleepTime = System.currentTimeMillis();
                selectorState = states.SHOOT_3;
                return true;
            case INTAKE_1:
                setDelay(states.INTAKE_1);
                selector.setPosition(intake1);
                sleepTime = System.currentTimeMillis();
                selectorState = states.INTAKE_1;
                return true;
            case INTAKE_2:
                setDelay(states.INTAKE_2);
                selector.setPosition(intake2);
                sleepTime = System.currentTimeMillis();
                selectorState = states.INTAKE_2;
                return true;
            case INTAKE_3:
                setDelay(states.INTAKE_3);
                selector.setPosition(intake3);
                sleepTime = System.currentTimeMillis();
                selectorState = states.INTAKE_3;
                return true;
            default:
                return false;
        }
    }


    public void setDelay(states newPos) {
        states currPos = getSelectorState();
        switch(currPos) {
            case INTAKE_1:
                switch (newPos) {
                    case INTAKE_1:
                        selectDelay = 0;
                        break;
                    case SHOOT_2:
                        selectDelay = baseDelay;
                        break;
                    case INTAKE_3:
                        selectDelay = 2 * baseDelay;
                        break;
                    case SHOOT_1:
                        selectDelay = 3 * baseDelay;
                        break;
                    case INTAKE_2:
                        selectDelay = 4 * baseDelay;
                        break;
                    case SHOOT_3:
                        selectDelay = 5 * baseDelay;
                        break;
                }
                break;
            case SHOOT_2:
                switch (newPos) {
                    case INTAKE_1:
                        selectDelay = baseDelay;
                        break;
                    case SHOOT_2:
                        selectDelay = 0;
                        break;
                    case INTAKE_3:
                        selectDelay = baseDelay;
                        break;
                    case SHOOT_1:
                        selectDelay = 2 * baseDelay;
                        break;
                    case INTAKE_2:
                        selectDelay = 3 * baseDelay;
                        break;
                    case SHOOT_3:
                        selectDelay = 4 * baseDelay;
                        break;
                }
                break;
            case INTAKE_3:
                switch (newPos) {
                    case INTAKE_1:
                        selectDelay = 2 * baseDelay;
                        break;
                    case SHOOT_2:
                        selectDelay = baseDelay;
                        break;
                    case INTAKE_3:
                        selectDelay = 0;
                        break;
                    case SHOOT_1:
                        selectDelay = baseDelay;
                        break;
                    case INTAKE_2:
                        selectDelay = 2 * baseDelay;
                        break;
                    case SHOOT_3:
                        selectDelay = 3 * baseDelay;
                        break;
                }
                break;
            case SHOOT_1:
                switch (newPos) {
                    case INTAKE_1:
                        selectDelay = 3 * baseDelay;
                        break;
                    case SHOOT_2:
                        selectDelay = 2 * baseDelay;
                        break;
                    case INTAKE_3:
                        selectDelay = baseDelay;
                        break;
                    case SHOOT_1:
                        selectDelay = 0;
                        break;
                    case INTAKE_2:
                        selectDelay = baseDelay;
                        break;
                    case SHOOT_3:
                        selectDelay = 2 * baseDelay;
                        break;
                }
                break;
            case INTAKE_2:
                switch (newPos) {
                    case INTAKE_1:
                        selectDelay = 4 * baseDelay;
                        break;
                    case SHOOT_2:
                        selectDelay = 3 * baseDelay;
                        break;
                    case INTAKE_3:
                        selectDelay = 2 * baseDelay;
                        break;
                    case SHOOT_1:
                        selectDelay = baseDelay;
                        break;
                    case INTAKE_2:
                        selectDelay = 0;
                        break;
                    case SHOOT_3:
                        selectDelay = baseDelay;
                        break;
                }
                break;
            case SHOOT_3:
                switch (newPos) {
                    case INTAKE_1:
                        selectDelay = 5 * baseDelay;
                        break;
                    case SHOOT_2:
                        selectDelay = 4 * baseDelay;
                        break;
                    case INTAKE_3:
                        selectDelay = 3 * baseDelay;
                        break;
                    case SHOOT_1:
                        selectDelay = 2 * baseDelay;
                        break;
                    case INTAKE_2:
                        selectDelay = baseDelay;
                        break;
                    case SHOOT_3:
                        selectDelay = 0;
                        break;
                }
                break;
        }
    }

    //      here lies all our overloaded bullshit for testing


    public boolean setStart(states pos, int shootOrder, Telemetry telemetry){
        this.shootOrder = shootOrder;
        this.shootStartState = pos;
        telemetry.addData("shootStartState: ", pos);
        switch (shootOrder) {
            case 21:
                this.shootEndState = states.SHOOT_3;
                break;
            case 22:
                this.shootEndState = states.SHOOT_2;
                break;
            case 23:
                this.shootEndState = states.SHOOT_1;
                break;
        }
        telemetry.addData("shootEndState: ", shootEndState);
        switch (pos) {
            case SHOOT_1:
                setPosition(states.SHOOT_1, telemetry);
                break;
            case SHOOT_2:
                setPosition(states.SHOOT_2, telemetry);
                break;
            case SHOOT_3:
                setPosition(states.SHOOT_3, telemetry);
                break;
            default:
                return false;
        }
        return true;
    }

    public void nextPos(Telemetry telemetry) {
        switch (shootOrder) {
            case 21:
                switch (selectorState) {
                    case SHOOT_1:
                        setPosition(states.SHOOT_2, telemetry);
                        break;
                    case SHOOT_2:
                        setPosition(states.SHOOT_3, telemetry);
                        break;
                    case SHOOT_3:
                        setPosition(states.SHOOT_1, telemetry);
                        break;
                }
                break;
            case 22:
                switch (selectorState) {
                    case SHOOT_3:
                        setPosition(states.SHOOT_1, telemetry);
                        break;
                    case SHOOT_1:
                        setPosition(states.SHOOT_2, telemetry);
                        break;
                    case SHOOT_2:
                        setPosition(states.SHOOT_3, telemetry);
                        break;
                }
                break;
            case 23:
                switch (selectorState) {
                    case SHOOT_3:
                        setPosition(states.SHOOT_2, telemetry);
                        break;
                    case SHOOT_2:
                        setPosition(states.SHOOT_1, telemetry);
                        break;
                    case SHOOT_1:
                        setPosition(states.SHOOT_3, telemetry);
                        break;
                }
                break;
        }
    }

    public boolean setPosition(states pos, Telemetry telemetry){
        telemetry.addData("Moving to ", pos);
        switch(pos) {
            case SHOOT_1:
                setDelay(states.SHOOT_1, telemetry);
                selector.setPosition(shoot1);
                sleepTime = System.currentTimeMillis();
                selectorState = states.SHOOT_1;
                break;
            case SHOOT_2:
                setDelay(states.SHOOT_2, telemetry);
                selector.setPosition(shoot2);
                sleepTime = System.currentTimeMillis();
                selectorState = states.SHOOT_2;
                break;
            case SHOOT_3:
                setDelay(states.SHOOT_3, telemetry);
                selector.setPosition(shoot3);
                sleepTime = System.currentTimeMillis();
                selectorState = states.SHOOT_3;
                break;
            case INTAKE_1:
                setDelay(states.INTAKE_1, telemetry);
                selector.setPosition(intake1);
                sleepTime = System.currentTimeMillis();
                selectorState = states.INTAKE_1;
                break;
            case INTAKE_2:
                setDelay(states.INTAKE_2, telemetry);
                selector.setPosition(intake2);
                sleepTime = System.currentTimeMillis();
                selectorState = states.INTAKE_2;
                break;
            case INTAKE_3:
                setDelay(states.INTAKE_3, telemetry);
                selector.setPosition(intake3);
                sleepTime = System.currentTimeMillis();
                selectorState = states.INTAKE_3;
                break;
            default:
                return false;
        }
        telemetry.addData("selectorState: ", selectorState);
        return true;
    }
    public void setDelay(states newPos, Telemetry telemetry) {
        states currPos = getSelectorState();
        telemetry.addLine("Setting selectDelay value...");
        telemetry.addData("currPos: ", currPos);
        telemetry.addData("newPos: ", newPos);
        switch(currPos) {
            case INTAKE_1:
                switch (newPos) {
                    case INTAKE_1:
                        selectDelay = 0;
                        break;
                    case SHOOT_2:
                        selectDelay = baseDelay;
                        break;
                    case INTAKE_3:
                        selectDelay = 2 * baseDelay;
                        break;
                    case SHOOT_1:
                        selectDelay = 3 * baseDelay;
                        break;
                    case INTAKE_2:
                        selectDelay = 4 * baseDelay;
                        break;
                    case SHOOT_3:
                        selectDelay = 5 * baseDelay;
                        break;
                }
                break;
            case SHOOT_2:
                switch (newPos) {
                    case INTAKE_1:
                        selectDelay = baseDelay;
                        break;
                    case SHOOT_2:
                        selectDelay = 0;
                        break;
                    case INTAKE_3:
                        selectDelay = baseDelay;
                        break;
                    case SHOOT_1:
                        selectDelay = 2 * baseDelay;
                        break;
                    case INTAKE_2:
                        selectDelay = 3 * baseDelay;
                        break;
                    case SHOOT_3:
                        selectDelay = 4 * baseDelay;
                        break;
                }
                break;
            case INTAKE_3:
                switch (newPos) {
                    case INTAKE_1:
                        selectDelay = 2 * baseDelay;
                        break;
                    case SHOOT_2:
                        selectDelay = baseDelay;
                        break;
                    case INTAKE_3:
                        selectDelay = 0;
                        break;
                    case SHOOT_1:
                        selectDelay = baseDelay;
                        break;
                    case INTAKE_2:
                        selectDelay = 2 * baseDelay;
                        break;
                    case SHOOT_3:
                        selectDelay = 3 * baseDelay;
                        break;
                }
                break;
            case SHOOT_1:
                switch (newPos) {
                    case INTAKE_1:
                        selectDelay = 3 * baseDelay;
                        break;
                    case SHOOT_2:
                        selectDelay = 2 * baseDelay;
                        break;
                    case INTAKE_3:
                        selectDelay = baseDelay;
                        break;
                    case SHOOT_1:
                        selectDelay = 0;
                        break;
                    case INTAKE_2:
                        selectDelay = baseDelay;
                        break;
                    case SHOOT_3:
                        selectDelay = 2 * baseDelay;
                        break;
                }
                break;
            case INTAKE_2:
                switch (newPos) {
                    case INTAKE_1:
                        selectDelay = 4 * baseDelay;
                        break;
                    case SHOOT_2:
                        selectDelay = 3 * baseDelay;
                        break;
                    case INTAKE_3:
                        selectDelay = 2 * baseDelay;
                        break;
                    case SHOOT_1:
                        selectDelay = baseDelay;
                        break;
                    case INTAKE_2:
                        selectDelay = 0;
                        break;
                    case SHOOT_3:
                        selectDelay = baseDelay;
                        break;
                }
                break;
            case SHOOT_3:
                switch (newPos) {
                    case INTAKE_1:
                        selectDelay = 5 * baseDelay;
                        break;
                    case SHOOT_2:
                        selectDelay = 4 * baseDelay;
                        break;
                    case INTAKE_3:
                        selectDelay = 3 * baseDelay;
                        break;
                    case SHOOT_1:
                        selectDelay = 2 * baseDelay;
                        break;
                    case INTAKE_2:
                        selectDelay = baseDelay;
                        break;
                    case SHOOT_3:
                        selectDelay = 0;
                        break;
                }
        }
        telemetry.addData("selectDelay: ", selectDelay);
    }

}