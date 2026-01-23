package org.firstinspires.ftc.teamcode.robot;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

public class Movement {
 private final Follower follower;
 private final Telemetry telemetry;

    public Movement(HardwareMap hardwareMap, Telemetry telemetry) {

        follower = Constants.createFollower(hardwareMap);
        if (follower == null)
            throw new RuntimeException("PEDRO FOLLOWER FAILED TO CREATE");
        follower.setStartingPose(new Pose(0,0,0));
        follower.update();


        this.telemetry = telemetry;
    }


    public void startTeleop() {
        follower.startTeleOpDrive();
    }

    public void setTeleop(double y, double x, double heading) {
            follower.setTeleOpDrive(-y, -x, heading, false);
    }

    public void update(Gamepad gamepad1) {
        follower.update();
        // telemetry
        telemetry.addData("x, y", follower.getPose().getX() + " " + follower.getPose().getY());
        telemetry.addData("heading", Math.toDegrees(follower.getPose().getHeading()));

        setTeleop(gamepad1.left_stick_x, gamepad1.left_stick_y, gamepad1.right_stick_x);
    }


}
