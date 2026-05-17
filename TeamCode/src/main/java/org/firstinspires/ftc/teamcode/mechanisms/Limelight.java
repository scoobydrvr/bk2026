package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

import java.util.List;

public class Limelight {
    private Limelight3A limelight = null;
    private LLResult results;
    private List<LLResultTypes.FiducialResult> fiducials;

    public void init(HardwareMap hwMap) {
        limelight = hwMap.get(Limelight3A.class, "limelight");

        limelight.setPollRateHz(100);
        limelight.start();
        limelight.pipelineSwitch(0);
    }

    public boolean getResults() {
        results = limelight.getLatestResult();
        if (results != null && results.isValid()) {
            fiducials = results.getFiducialResults();
            return true;
        }
        return false;
    }

    public String getStatus() {
//        String message = "ll status: " + limelight.getStatus() + "\n";
        String message = "limelight connected: " + limelight.isConnected();
        if(!limelight.isConnected()) {
            message += "!!! Limelight not connected - DO NOT START !!!" + "\n";
        }
        return message;
    }

    public int getTicksCorrectionById(int id){
        double bearing;
        if(!getResults())
        {
            return 5553;
        }
        for(LLResultTypes.FiducialResult fiducial: fiducials) {
            Pose3D robotPose = fiducial.getRobotPoseTargetSpace();
            if(fiducial.getFiducialId() == id){
//                return robotPose.getOrientation().getPitch(AngleUnit.DEGREES);
                bearing = fiducial.getTargetXDegrees();
                //28 ticks per motor rev, 26.9:1 gear box, 4:1 turret gearing is 3,012.8 ticks per turret rev
                //3012.8 ticks per turret rev = 8.37 ticks per turret deg
                int ticksCorrection = (int) (bearing * 8.37);
                return ticksCorrection;
            }
        }
        return 5553;
    }

    public double getRangeById(int id){
        double range = 0;
        if(!getResults()){
            range =  0;
        }
        for(LLResultTypes.FiducialResult fiducial: fiducials) {
            Pose3D robotPose = fiducial.getRobotPoseTargetSpace();
            if(fiducial.getFiducialId() == id){
                range = Math.abs(robotPose.getPosition().z);
            }
        }
        return range;
    }

    public int getTeam(){
        if(!getResults()){
            return 0;
        }
        for(LLResultTypes.FiducialResult fid: fiducials) {
            if(fid.getFiducialId() == 24){
                return 24;
            }
            else if(fid.getFiducialId() == 20) {
                return 20;
            }
        }
        return 0;
    }

    public int getObelisk() {
        if(!getResults()){
            return 0;
        }
        for(LLResultTypes.FiducialResult fid: fiducials) {
            if (fid.getFiducialId() == 21) {
                return 21;
            }
            else if(fid.getFiducialId() == 22) {
                return 22;
            }
            else if(fid.getFiducialId() == 23) {
                return 23;
            }
        }
        return 0;
    }
}