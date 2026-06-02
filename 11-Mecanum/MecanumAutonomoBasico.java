package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.Range;

@Autonomous(name = "Mecanum Autonomo Basico", group = "Exemplos")
public class MecanumAutonomoBasico extends LinearOpMode {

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
        rodaFrenteEsquerda.setDirection(DcMotor.Direction.REVERSE);
        rodaTrasEsquerda.setDirection(DcMotor.Direction.REVERSE);
        rodaFrenteDireita.setDirection(DcMotor.Direction.FORWARD);
        rodaTrasDireita.setDirection(DcMotor.Direction.FORWARD);

        rodaFrenteEsquerda.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rodaFrenteDireita.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rodaTrasEsquerda.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rodaTrasDireita.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addLine("Mecanum Autonomo pronto");
        telemetry.update();

        waitForStart();

        if (opModeIsActive()) {
            moverMecanum(0.45, 0.0, 0.0, 900);   // Frente
            pararMotores(250);

            moverMecanum(0.0, 0.45, 0.0, 700);   // Lateral para a direita
            pararMotores(250);

            moverMecanum(0.0, 0.0, 0.35, 600);   // Giro para a direita
            pararMotores(250);

            moverMecanum(-0.45, 0.0, 0.0, 700);  // Re
            pararMotores(0);

            telemetry.addLine("Autonomo finalizado");
            telemetry.update();
        }
    }

    private void moverMecanum(double axial, double lateral, double yaw, long tempoMs) {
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

        rodaFrenteEsquerda.setPower(Range.clip(potenciaFrenteEsquerda, -1.0, 1.0));
        rodaFrenteDireita.setPower(Range.clip(potenciaFrenteDireita, -1.0, 1.0));
        rodaTrasEsquerda.setPower(Range.clip(potenciaTrasEsquerda, -1.0, 1.0));
        rodaTrasDireita.setPower(Range.clip(potenciaTrasDireita, -1.0, 1.0));

        telemetry.addData("Axial", axial);
        telemetry.addData("Lateral", lateral);
        telemetry.addData("Yaw", yaw);
        telemetry.addData("Tempo ms", tempoMs);
        telemetry.update();

        sleep(tempoMs);
    }

    private void pararMotores(long pausaMs) {
        rodaFrenteEsquerda.setPower(0);
        rodaFrenteDireita.setPower(0);
        rodaTrasEsquerda.setPower(0);
        rodaTrasDireita.setPower(0);

        if (pausaMs > 0) {
            sleep(pausaMs);
        }
    }
}
