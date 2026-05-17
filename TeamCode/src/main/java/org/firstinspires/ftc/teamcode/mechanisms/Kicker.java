package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.kickDelay;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.kickerDown;
import static org.firstinspires.ftc.teamcode.mechanisms.botConstants.kickerUp;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Kicker {
    private Servo kicker = null;

    public void init(HardwareMap hwMap) {
        kicker = hwMap.get(Servo.class, "kicker");
    }

    public void kick() {
        kicker.setPosition(kickerUp);
        long sleepTime = System.currentTimeMillis();
        while(System.currentTimeMillis() - sleepTime < kickDelay);
        kicker.setPosition(kickerDown);
        sleepTime = System.currentTimeMillis();
        while(System.currentTimeMillis() - sleepTime < kickDelay);
    }
}