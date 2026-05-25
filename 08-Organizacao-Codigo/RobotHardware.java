package org.firstinspires.ftc.teamcode.manual.organizado;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class RobotHardware {

    public DcMotor rodaEsquerda;
    public DcMotor rodaDireita;
    public DcMotor motorBraco;
    public Servo garra;

    public void init(HardwareMap hardwareMap) {
        rodaEsquerda = hardwareMap.get(DcMotor.class, Constants.RODA_ESQUERDA);
        rodaDireita = hardwareMap.get(DcMotor.class, Constants.RODA_DIREITA);
        motorBraco = hardwareMap.get(DcMotor.class, Constants.MOTOR_BRACO);
        garra = hardwareMap.get(Servo.class, Constants.GARRA);

        rodaEsquerda.setDirection(DcMotor.Direction.FORWARD);
        rodaDireita.setDirection(DcMotor.Direction.REVERSE);

        motorBraco.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void pararTudo() {
        rodaEsquerda.setPower(0);
        rodaDireita.setPower(0);
        motorBraco.setPower(0);
    }
}
