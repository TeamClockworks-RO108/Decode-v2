package org.firstinspires.ftc.teamcode.robot;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.util.StateMachine;

public class Sorter {

    private DcMotor middleWheel;

    private DcMotorEx flywheel;


    private Servo ramp;

    private double spammingRamp = 0.37, sortingRamp = 0.1;

    private Servo barrier;

    private double spammingBarrier = 0.55, sortingBarrier = 0.355;


    private enum States {
        SPAM,
        SORTING,

        SHOOTING,
    };

    public enum Command {
        TOGGLE,
        LAUNCH,
    };

    private Command unexecutedCommand = null;

    public void command(Command command){
        unexecutedCommand = command;
    }

    private StateMachine<States> fsm = new StateMachine<>(States.SPAM);

    public Sorter(HardwareMap hardwareMap){
        middleWheel = hardwareMap.get(DcMotor.class, "sortingWheel");

        middleWheel.setDirection(DcMotorSimple.Direction.REVERSE);

        ramp = hardwareMap.get(Servo.class, "ramp");
        barrier = hardwareMap.get(Servo.class, "barrier" );

        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        flywheel.setDirection(DcMotorSimple.Direction.REVERSE);

        spammingPose();

        setupFSM();
    }

    public void gather(double power){
        middleWheel.setPower(power);
    }

    public void startFlywheel(){
        flywheel.setVelocity(6000);
    }

    public void stopFlywheel(){
        flywheel.setVelocity(0);
    }


    public void stop(){
        middleWheel.setPower(0);
    }

    public void sortingPose(){
        ramp.setPosition(sortingRamp);
        barrier.setPosition(sortingBarrier);
    }

    public void spammingPose(){
        ramp.setPosition(spammingRamp);
        barrier.setPosition(spammingBarrier);
    }

    private void setupFSM(){
        fsm.init();

        fsm.onStateEnter(States.SPAM, () -> {
            spammingPose();
        });

        fsm.onStateUpdate(States.SPAM, () -> {
            if (unexecutedCommand == Command.TOGGLE){
                unexecutedCommand = null;
                return States.SORTING;
            }
            if(unexecutedCommand == Command.LAUNCH){
                unexecutedCommand = null;
                return States.SHOOTING;
            }
            return null;
        });

        fsm.onStateEnter(States.SORTING, () -> {
            sortingPose();
        });

        fsm.onStateUpdate(States.SORTING, () -> {
            if(unexecutedCommand == Command.TOGGLE){
                unexecutedCommand = null;
                return States.SPAM;
            }
            return null;
        });


    }

    public void updateFSM(){
        fsm.update();
    }
}
