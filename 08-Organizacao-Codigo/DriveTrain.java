package org.firstinspires.ftc.teamcode.manual.organizado;

import com.qualcomm.robotcore.util.Range;

public class DriveTrain {

    private final RobotHardware robot;

    public DriveTrain(RobotHardware robot) {
        this.robot = robot;
    }

    public void dirigirTanque(double drive, double turn) {
        double potenciaEsquerda = Range.clip(drive + turn, -1.0, 1.0);
        double potenciaDireita = Range.clip(drive - turn, -1.0, 1.0);

        robot.rodaEsquerda.setPower(potenciaEsquerda);
        robot.rodaDireita.setPower(potenciaDireita);
    }

    public void parar() {
        robot.rodaEsquerda.setPower(0);
        robot.rodaDireita.setPower(0);
    }
}
