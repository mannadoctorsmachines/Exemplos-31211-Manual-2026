package org.firstinspires.ftc.teamcode.manual;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "Manual 02 - Teste HardwareMap")
public class TesteHardwareMap extends LinearOpMode {

    private DcMotor rodaEsquerda;
    private DcMotor rodaDireita;

    @Override
    public void runOpMode() {
        // Os nomes entre aspas precisam ser iguais aos nomes configurados no Driver Hub.
        rodaEsquerda = hardwareMap.get(DcMotor.class, "rodaEsquerda");
        rodaDireita = hardwareMap.get(DcMotor.class, "rodaDireita");

        rodaEsquerda.setDirection(DcMotor.Direction.FORWARD);
        rodaDireita.setDirection(DcMotor.Direction.REVERSE);

        telemetry.addData("Status", "Motores encontrados pelo hardwareMap");
        telemetry.addData("Motor esquerdo", "rodaEsquerda");
        telemetry.addData("Motor direito", "rodaDireita");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            telemetry.addData("Status", "HardwareMap funcionando");
            telemetry.update();
        }
    }
}
