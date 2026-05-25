package org.firstinspires.ftc.teamcode.manual;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Manual 05 - Teste Motores e Servos")
public class TesteMotoresServos extends LinearOpMode {

    private DcMotor motorBraco;
    private Servo garra;

    private static final double POTENCIA_MOTOR = 0.35;
    private static final double GARRA_FECHADA = 0.0;
    private static final double GARRA_ABERTA = 1.0;

    @Override
    public void runOpMode() {
        motorBraco = hardwareMap.get(DcMotor.class, "motorBraco");
        garra = hardwareMap.get(Servo.class, "garra");

        motorBraco.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addData("Status", "Pronto para testar motor e servo");
        telemetry.addLine("A: abre garra | B: fecha garra");
        telemetry.addLine("RT: motor sobe | LT: motor desce");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.right_trigger > 0.1) {
                motorBraco.setPower(POTENCIA_MOTOR);
            } else if (gamepad1.left_trigger > 0.1) {
                motorBraco.setPower(-POTENCIA_MOTOR);
            } else {
                motorBraco.setPower(0);
            }

            if (gamepad1.a) {
                garra.setPosition(GARRA_ABERTA);
            } else if (gamepad1.b) {
                garra.setPosition(GARRA_FECHADA);
            }

            telemetry.addData("Motor braço", motorBraco.getPower());
            telemetry.addData("Posição garra", garra.getPosition());
            telemetry.update();
        }
    }
}
