package org.firstinspires.ftc.teamcode.manual.sensores;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "Manual 09 - Teste Encoder Telemetry")
public class TesteEncoderTelemetry extends LinearOpMode {

    private DcMotor rodaEsquerda;
    private DcMotor rodaDireita;

    @Override
    public void runOpMode() {
        rodaEsquerda = hardwareMap.get(DcMotor.class, "rodaEsquerda");
        rodaDireita = hardwareMap.get(DcMotor.class, "rodaDireita");

        rodaEsquerda.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rodaDireita.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        rodaEsquerda.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rodaDireita.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        telemetry.addData("Status", "Encoders zerados");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            telemetry.addData("Encoder esquerdo", rodaEsquerda.getCurrentPosition());
            telemetry.addData("Encoder direito", rodaDireita.getCurrentPosition());
            telemetry.update();
        }
    }
}
