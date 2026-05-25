package org.firstinspires.ftc.teamcode.manual.sensores;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.ColorSensor;

@TeleOp(name = "Manual 09 - Teste Sensor Cor")
public class TesteColorSensor extends LinearOpMode {

    private ColorSensor sensorCor;

    @Override
    public void runOpMode() {
        sensorCor = hardwareMap.get(ColorSensor.class, "sensorCor");

        telemetry.addData("Status", "Sensor de cor pronto");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            telemetry.addData("Vermelho", sensorCor.red());
            telemetry.addData("Verde", sensorCor.green());
            telemetry.addData("Azul", sensorCor.blue());
            telemetry.addData("Alpha", sensorCor.alpha());
            telemetry.update();
        }
    }
}
