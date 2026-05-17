package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    double intakePower = 1;
    private DcMotor intake = null;

    public void init(HardwareMap hwMap){
        intake = hwMap.get(DcMotor.class, "topIntake");
    }

    public void intakeOn(){
        intake.setPower(intakePower);
    }

    public void intakeOff(){
        intake.setPower(0);
    }
}