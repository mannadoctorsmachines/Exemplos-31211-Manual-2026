package org.firstinspires.ftc.teamcode.manual.organizado;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Manual 08 - TeleOp Organizado")
public class TeleOpOrganizado extends LinearOpMode {

    private final RobotHardware robot = new RobotHardware();
    private DriveTrain driveTrain;

    @Override
    public void runOpMode() {
        robot.init(hardwareMap);
        driveTrain = new DriveTrain(robot);

        telemetry.addData("Status", "Código organizado pronto");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            double drive = -gamepad1.left_stick_y;
            double turn = gamepad1.right_stick_x;

            driveTrain.dirigirTanque(drive, turn);

            if (gamepad2.a) {
                robot.garra.setPosition(Constants.GARRA_ABERTA);
            } else if (gamepad2.b) {
                robot.garra.setPosition(Constants.GARRA_FECHADA);
            }

            if (gamepad2.right_trigger > 0.1) {
                robot.motorBraco.setPower(Constants.POTENCIA_LENTA);
            } else if (gamepad2.left_trigger > 0.1) {
                robot.motorBraco.setPower(-Constants.POTENCIA_LENTA);
            } else {
                robot.motorBraco.setPower(0);
            }

            telemetry.addData("Drive", drive);
            telemetry.addData("Turn", turn);
            telemetry.addData("Garra", robot.garra.getPosition());
            telemetry.update();
        }

        robot.pararTudo();
    }
}
