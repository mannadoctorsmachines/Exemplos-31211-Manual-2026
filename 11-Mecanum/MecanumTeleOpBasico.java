package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.Range;

@TeleOp(name = "Mecanum TeleOp Basico", group = "Exemplos")
public class MecanumTeleOpBasico extends LinearOpMode {

    private DcMotor rodaFrenteEsquerda;
    private DcMotor rodaFrenteDireita;
    private DcMotor rodaTrasEsquerda;
    private DcMotor rodaTrasDireita;

    @Override
    public void runOpMode() {
        rodaFrenteEsquerda = hardwareMap.get(DcMotor.class, "rodaFrenteEsquerda");
        rodaFrenteDireita = hardwareMap.get(DcMotor.class, "rodaFrenteDireita");
        rodaTrasEsquerda = hardwareMap.get(DcMotor.class, "rodaTrasEsquerda");
        rodaTrasDireita = hardwareMap.get(DcMotor.class, "rodaTrasDireita");

        // A direção dos motores pode variar conforme a montagem do robô.
        // Se o robô andar ou girar invertido, ajuste FORWARD/REVERSE.
        rodaFrenteEsquerda.setDirection(DcMotor.Direction.REVERSE);
        rodaTrasEsquerda.setDirection(DcMotor.Direction.REVERSE);
        rodaFrenteDireita.setDirection(DcMotor.Direction.FORWARD);
        rodaTrasDireita.setDirection(DcMotor.Direction.FORWARD);

        rodaFrenteEsquerda.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rodaFrenteDireita.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rodaTrasEsquerda.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rodaTrasDireita.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addLine("Mecanum TeleOp pronto");
        telemetry.addLine("Esquerdo: frente/tras | Esquerdo X: lateral | Direito X: giro");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            double axial = -gamepad1.left_stick_y;   // Frente e tras
            double lateral = gamepad1.left_stick_x;  // Movimento lateral
            double yaw = gamepad1.right_stick_x;     // Rotacao

            double fatorVelocidade = gamepad1.right_bumper ? 0.45 : 1.0;

            double potenciaFrenteEsquerda = axial + lateral + yaw;
            double potenciaFrenteDireita = axial - lateral - yaw;
            double potenciaTrasEsquerda = axial - lateral + yaw;
            double potenciaTrasDireita = axial + lateral - yaw;

            double maiorValor = Math.max(Math.abs(potenciaFrenteEsquerda), Math.abs(potenciaFrenteDireita));
            maiorValor = Math.max(maiorValor, Math.abs(potenciaTrasEsquerda));
            maiorValor = Math.max(maiorValor, Math.abs(potenciaTrasDireita));

            if (maiorValor > 1.0) {
                potenciaFrenteEsquerda /= maiorValor;
                potenciaFrenteDireita /= maiorValor;
                potenciaTrasEsquerda /= maiorValor;
                potenciaTrasDireita /= maiorValor;
            }

            rodaFrenteEsquerda.setPower(Range.clip(potenciaFrenteEsquerda * fatorVelocidade, -1.0, 1.0));
            rodaFrenteDireita.setPower(Range.clip(potenciaFrenteDireita * fatorVelocidade, -1.0, 1.0));
            rodaTrasEsquerda.setPower(Range.clip(potenciaTrasEsquerda * fatorVelocidade, -1.0, 1.0));
            rodaTrasDireita.setPower(Range.clip(potenciaTrasDireita * fatorVelocidade, -1.0, 1.0));

            telemetry.addData("Axial", axial);
            telemetry.addData("Lateral", lateral);
            telemetry.addData("Yaw", yaw);
            telemetry.addData("Modo lento", gamepad1.right_bumper ? "Ativo" : "Desativado");
            telemetry.update();
        }
    }
}
