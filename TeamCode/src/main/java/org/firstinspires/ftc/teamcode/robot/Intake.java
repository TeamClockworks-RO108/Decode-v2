package org.firstinspires.ftc.teamcode.robot;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    private DcMotor intakeMotor;

    public Intake(HardwareMap hardwareMap){
        intakeMotor = hardwareMap.get(DcMotor.class, "intake");
    }

    public void gather(){
        intakeMotor.setPower(1);
    }

    public void eject(){
        intakeMotor.setPower(-1);
    }

    public void stop(){
        intakeMotor.setPower(0);
    }
}
