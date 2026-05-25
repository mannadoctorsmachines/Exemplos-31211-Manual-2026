package org.firstinspires.ftc.teamcode.manual;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous(name = "Manual 07 - Autonomo Encoder Basico")
public class AutonomoEncoderBasico extends LinearOpMode {

    private DcMotor rodaEsquerda;
    private DcMotor rodaDireita;

    static final double COUNTS_PER_MOTOR_REV = 537.7;
    static final double DRIVE_GEAR_REDUCTION = 1.0;
    static final double WHEEL_DIAMETER_CM = 9.6;

    static final double COUNTS_PER_CM =
            (COUNTS_PER_MOTOR_REV * DRIVE_GEAR_REDUCTION) / (WHEEL_DIAMETER_CM * Math.PI);

    static final double DRIVE_SPEED = 0.35;
    static final double TURN_SPEED = 0.30;

    @Override
    public void runOpMode() {
        rodaEsquerda = hardwareMap.get(DcMotor.class, "rodaEsquerda");
        rodaDireita = hardwareMap.get(DcMotor.class, "rodaDireita");

        rodaEsquerda.setDirection(DcMotor.Direction.FORWARD);
        rodaDireita.setDirection(DcMotor.Direction.REVERSE);

        rodaEsquerda.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rodaDireita.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        rodaEsquerda.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rodaDireita.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        telemetry.addData("Status", "Pronto para iniciar autônomo");
        telemetry.update();

        waitForStart();

        encoderDrive(DRIVE_SPEED, 50, 50, 5.0);
        encoderDrive(TURN_SPEED, 25, -25, 4.0);
        encoderDrive(DRIVE_SPEED, -30, -30, 4.0);

        telemetry.addData("Status", "Autônomo finalizado");
        telemetry.update();
        sleep(1000);
    }

    public void encoderDrive(double speed, double leftCm, double rightCm, double timeoutS) {
        int newLeftTarget;
        int newRightTarget;

        if (opModeIsActive()) {
            newLeftTarget = rodaEsquerda.getCurrentPosition() + (int) (leftCm * COUNTS_PER_CM);
            newRightTarget = rodaDireita.getCurrentPosition() + (int) (rightCm * COUNTS_PER_CM);

            rodaEsquerda.setTargetPosition(newLeftTarget);
            rodaDireita.setTargetPosition(newRightTarget);

            rodaEsquerda.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            rodaDireita.setMode(DcMotor.RunMode.RUN_TO_POSITION);

            resetRuntime();

            rodaEsquerda.setPower(Math.abs(speed));
            rodaDireita.setPower(Math.abs(speed));

            while (opModeIsActive()
                    && getRuntime() < timeoutS
                    && rodaEsquerda.isBusy()
                    && rodaDireita.isBusy()) {

                telemetry.addData("Alvo esquerdo", newLeftTarget);
                telemetry.addData("Alvo direito", newRightTarget);
                telemetry.addData("Atual esquerdo", rodaEsquerda.getCurrentPosition());
                telemetry.addData("Atual direito", rodaDireita.getCurrentPosition());
                telemetry.update();
            }

            rodaEsquerda.setPower(0);
            rodaDireita.setPower(0);

            rodaEsquerda.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            rodaDireita.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

            sleep(250);
        }
    }
}
