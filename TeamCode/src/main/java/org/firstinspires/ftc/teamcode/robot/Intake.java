package org.firstinspires.ftc.teamcode.robot;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    private DcMotor intakeMotor;

    public Intake(HardwareMap hardwareMap){
        intakeMotor = hardwareMap.get(DcMotor.class, "intake");
    }

    public void gather(double power){
        intakeMotor.setPower(power );
    }

    public void eject(double power){
        intakeMotor.setPower(-power);
    }

    public void stop(){
        intakeMotor.setPower(0);
    }
}
