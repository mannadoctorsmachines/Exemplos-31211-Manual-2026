package org.firstinspires.ftc.teamcode.manual;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Manual 10 - Template Teste Seguro")
public class TemplateTesteSeguro extends LinearOpMode {

    @Override
    public void runOpMode() {
        telemetry.addLine("Antes de iniciar:");
        telemetry.addLine("1. Confira se o robô está apoiado ou em área segura");
        telemetry.addLine("2. Confira bateria e conexão");
        telemetry.addLine("3. Confira se a OpMode correta foi selecionada");
        telemetry.addLine("4. Comece com potência baixa");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            telemetry.addData("Status", "Teste em andamento");
            telemetry.addData("Tempo ativo", "%.2f s", getRuntime());
            telemetry.update();
        }
    }
}
