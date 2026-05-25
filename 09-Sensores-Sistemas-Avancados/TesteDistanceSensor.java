package org.firstinspires.ftc.teamcode.manual.sensores;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DistanceSensor;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

@TeleOp(name = "Manual 09 - Teste Sensor Distancia")
public class TesteDistanceSensor extends LinearOpMode {

    private DistanceSensor sensorDistancia;

    @Override
    public void runOpMode() {
        sensorDistancia = hardwareMap.get(DistanceSensor.class, "sensorDistancia");

        telemetry.addData("Status", "Sensor de distância pronto");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            double distanciaCm = sensorDistancia.getDistance(DistanceUnit.CM);

            telemetry.addData("Distância", "%.2f cm", distanciaCm);

            if (distanciaCm < 10) {
                telemetry.addLine("Objeto próximo");
            }

            telemetry.update();
        }
    }
}
