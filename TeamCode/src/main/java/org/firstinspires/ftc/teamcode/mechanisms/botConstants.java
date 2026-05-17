package org.firstinspires.ftc.teamcode.mechanisms;

import com.pedropathing.geometry.Pose;

public class botConstants {
    //  Intake Constants

    //  Kicker Constants
    public static double kickerUp = 1;
    public static double kickerDown = 0.675;
    public static long kickDelay = 200;

    //  Limelight Constants

    //  Selector Constants
    public static double shoot1 = 0.625;
    public static double shoot2 = 0.249;
    public static double shoot3 = 1.0;
    public static double intake1 = 0.05;
    public static double intake2 = .8117;
    public static double intake3 = .4437;
    public static long baseDelay = 250;

    //  Shooter Constants
    // 141.7323" = 3.6 m
    // 55.118111" = 1.4 m
//    public static double rangeMax = 141.7323;
    public static double rangeMax = 3.6;
//    public static double rangeMin = 55.11811;
    public static double rangeMin = 1.4;
    public static double vMax = 1850;
    public static double vMin = 1425;
    public static double pTerm = 30;
    public static double iTerm = 0;
    public static double dTerm = 0.1;
    public static double fTerm = 10.0;
    public static double tol = 0.15;

    //  Turret Constants
    public static Pose blueTargetPose = new Pose(6, 138, 0);
    public static Pose redTargetPose = new Pose(138, 138, 0);
    public static int blueMaxCCWTics = -1490;
    public static int blueMaxCWTics = 120;
    public static int redMaxCCWTics = -100;
    public static int redMaxCWTics = 1510;
    public static double blueOriginalAngle = 95.62;
    public static double redOriginalAngle = 83.67;
}
