package org.firstinspires.ftc.teamcode.manual;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.Range;

@TeleOp(name = "Manual 03 - TeleOp Tanque Basico")
public class TeleOpTanqueBasico extends LinearOpMode {

    private DcMotor rodaEsquerda;
    private DcMotor rodaDireita;

    @Override
    public void runOpMode() {
        rodaEsquerda = hardwareMap.get(DcMotor.class, "rodaEsquerda");
        rodaDireita = hardwareMap.get(DcMotor.class, "rodaDireita");

        // A direção pode mudar dependendo da montagem física do robô.
        rodaEsquerda.setDirection(DcMotor.Direction.FORWARD);
        rodaDireita.setDirection(DcMotor.Direction.REVERSE);

        telemetry.addData("Status", "Pronto para iniciar");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            double drive = -gamepad1.left_stick_y;
            double turn = gamepad1.right_stick_x;

            double potenciaEsquerda = Range.clip(drive + turn, -1.0, 1.0);
            double potenciaDireita = Range.clip(drive - turn, -1.0, 1.0);

            rodaEsquerda.setPower(potenciaEsquerda);
            rodaDireita.setPower(potenciaDireita);

            telemetry.addData("Drive", drive);
            telemetry.addData("Turn", turn);
            telemetry.addData("Potência Esquerda", potenciaEsquerda);
            telemetry.addData("Potência Direita", potenciaDireita);
            telemetry.update();
        }
    }
}
