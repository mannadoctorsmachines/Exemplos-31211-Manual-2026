package org.firstinspires.ftc.teamcode.manual;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Manual 06 - Telemetry Diagnostico")
public class TelemetryDiagnostico extends LinearOpMode {

    @Override
    public void runOpMode() {
        int contador = 0;

        telemetry.addData("Status", "Aguardando START");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            contador++;

            telemetry.addData("Status", "OpMode rodando");
            telemetry.addData("Contador de ciclos", contador);
            telemetry.addData("Tempo ativo", "%.2f s", getRuntime());

            if (gamepad1.a) {
                telemetry.addLine("Botão A detectado");
            }

            if (gamepad1.b) {
                telemetry.addLine("Botão B detectado");
            }

            telemetry.addData("Left Stick Y", gamepad1.left_stick_y);
            telemetry.addData("Right Stick X", gamepad1.right_stick_x);
            telemetry.update();
        }
    }
}
