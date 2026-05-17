package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.Kicker;
import org.firstinspires.ftc.teamcode.mechanisms.Limelight;
import org.firstinspires.ftc.teamcode.mechanisms.Selector;
import org.firstinspires.ftc.teamcode.mechanisms.Shooter;
import org.firstinspires.ftc.teamcode.mechanisms.Turret;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

public class autoTrigAimTest extends OpMode {
    Intake intake = new Intake();
    Kicker kicker = new Kicker();
    Limelight limelight = new Limelight();
    Selector selector = new Selector();
    Shooter shooter = new Shooter();
    Turret turret = new Turret();

    int ticks;
    double range;
    int teamId = 20;

    public Follower follower;
    private int pathState = 0;
    public PathChain driveTo1, driveTo2, driveTo3, driveTo4;
    public Pose startPose = new Pose(64, 9, Math.toRadians(180));
    public Pose pose1 = new Pose(114, 114, Math.toRadians(180));
    public Pose pose2 = new Pose(114, 12, Math.toRadians(180));
    public Pose pose3 = new Pose(27, 114, Math.toRadians(180));
    public Pose pose4 = new Pose(27, 12, Math.toRadians(180));

    @Override
    public void init() {
        intake.init(hardwareMap);
        kicker.init(hardwareMap);
        limelight.init(hardwareMap);
        selector.init(hardwareMap);
        shooter.init(hardwareMap);
        turret.init(hardwareMap);

        turret.setOriginalAngle(90);

        follower = Constants.createFollower(hardwareMap);
        follower.setStartingPose(startPose);
        buildPaths();
    }

    @Override
    public void init_loop() {

    }

    @Override
    public void start() {

    }

    @Override
    public void loop() {
        String message = "";
        follower.update();
        message = turret.aimTrig(follower.getPose(), teamId);
        range = Double.parseDouble(message.substring(message.indexOf("range: ") + 7));
        pathState = autonomousPathUpdate();

        telemetry.addData("path: ", follower.getCurrentPathChain());
        telemetry.addData("state: ", pathState);
        telemetry.addData("ticks: ", ticks);
        telemetry.addData("range: ", range);
        telemetry.addLine(message);
        telemetry.update();
    }

    @Override
    public void stop(){

    }

    public void buildPaths() {
        driveTo1 = follower
                .pathBuilder()
                .addPath(new BezierLine(startPose, pose1))
                .setConstantHeadingInterpolation(pose1.getHeading())
                .build();
        driveTo2 = follower
                .pathBuilder()
                .addPath(new BezierLine(pose1, pose2))
                .setConstantHeadingInterpolation(pose2.getHeading())
                .build();
        driveTo3 = follower
                .pathBuilder()
                .addPath(new BezierLine(pose2, pose3))
                .setConstantHeadingInterpolation(pose3.getHeading())
                .build();
        driveTo4 = follower
                .pathBuilder()
                .addPath(new BezierLine(pose3, pose4))
                .setConstantHeadingInterpolation(pose4.getHeading())
                .build();
    }

    public int autonomousPathUpdate() {
        switch(pathState) {
            case 0:
                follower.followPath(driveTo1, 7, true);
                setPathState(1);
                break;
            case 1:
                follower.followPath(driveTo2, 7, true);
                setPathState(2);
                break;
            case 2:
                follower.followPath(driveTo3, 7, true);
                setPathState(3);
                break;
            case 3:
                follower.followPath(driveTo4, 7, true);
                setPathState(4);
                break;
        }
        return pathState;
    }

    public void setPathState(int pState) {
        pathState = pState;
    }
}
