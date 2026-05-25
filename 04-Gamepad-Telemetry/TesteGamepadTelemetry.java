package org.firstinspires.ftc.teamcode.manual;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Manual 04 - Teste Gamepad e Telemetry")
public class TesteGamepadTelemetry extends LinearOpMode {

    @Override
    public void runOpMode() {
        telemetry.addData("Status", "Conecte o gamepad e pressione START");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            double analogicoEsquerdoY = gamepad1.left_stick_y;
            double analogicoDireitoX = gamepad1.right_stick_x;
            double gatilhoDireito = gamepad1.right_trigger;
            double gatilhoEsquerdo = gamepad1.left_trigger;

            telemetry.addData("Botão A", gamepad1.a);
            telemetry.addData("Botão B", gamepad1.b);
            telemetry.addData("Botão X", gamepad1.x);
            telemetry.addData("Botão Y", gamepad1.y);

            telemetry.addData("Bumper esquerdo", gamepad1.left_bumper);
            telemetry.addData("Bumper direito", gamepad1.right_bumper);

            telemetry.addData("Analógico esquerdo Y", analogicoEsquerdoY);
            telemetry.addData("Analógico direito X", analogicoDireitoX);
            telemetry.addData("Gatilho esquerdo", gatilhoEsquerdo);
            telemetry.addData("Gatilho direito", gatilhoDireito);

            if (gamepad1.a) {
                telemetry.addLine("Ação: botão A pressionado");
            }

            telemetry.update();
        }
    }
}
