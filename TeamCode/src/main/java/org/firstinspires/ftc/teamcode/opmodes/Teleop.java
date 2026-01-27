package org.firstinspires.ftc.teamcode.opmodes;

import com.pedropathing.follower.Follower;
import com.pedropathing.follower.FollowerConstants;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


import org.firstinspires.ftc.teamcode.robot.Intake;
import org.firstinspires.ftc.teamcode.robot.Movement;
import org.firstinspires.ftc.teamcode.robot.Sorter;
import org.firstinspires.ftc.teamcode.util.EdgeDetector;

@TeleOp (name = "teleop")
public class Teleop extends OpMode {

    private Movement movement;
    private Intake intake;



    private Sorter sorter;

    private EdgeDetector controlIntake = new EdgeDetector(false);
    private EdgeDetector ejectIntake = new EdgeDetector(false);

    private EdgeDetector startSorting = new EdgeDetector(false);
    private EdgeDetector stopSorting = new EdgeDetector(false);

    private EdgeDetector switchModes = new EdgeDetector(false);

    private EdgeDetector toggleFlywheel = new EdgeDetector(false);

    private EdgeDetector startLaunching = new EdgeDetector(false);

    private EdgeDetector stopLaunching = new EdgeDetector(false);





    @Override
    public void init() {

        movement = new Movement(hardwareMap, telemetry);
        movement.startTeleop();
        movement.setTeleop(gamepad1.left_stick_x, gamepad1.left_stick_y, gamepad1.right_stick_x);
        intake = new Intake(hardwareMap);

        sorter = new Sorter(hardwareMap);

        controlIntake.onHold(() -> intake.gather(1));
        controlIntake.onRelease(() -> intake.stop());

        ejectIntake.onPress(() -> intake.eject(1));
        ejectIntake.onRelease(() -> intake.stop());

        startSorting.onPress(() -> sorter.gather(1));
        startSorting.onRelease(() -> sorter.stop());

        switchModes.onPress(() -> sorter.command(Sorter.Command.TOGGLE));

        startLaunching.onPress( () -> {sorter.startFlywheel();});

        stopLaunching.onPress( () -> {sorter.stopFlywheel();});


    }

    @Override
    public void start() {
        movement.startTeleop();

    }

    @Override
    public void loop() {
        movement.update(gamepad1);
        sorter.updateFSM();


        controlIntake.update(gamepad1.right_bumper);
        ejectIntake.update(gamepad1.left_bumper);

        startSorting.update(gamepad1.right_trigger > 0.01);


        switchModes.update(gamepad1.circle);

        startLaunching.update(gamepad1.dpad_up);
        stopLaunching.update(gamepad1.dpad_down);

    }
}
