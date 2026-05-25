package org.firstinspires.ftc.teamcode.manual.sensores;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

@TeleOp(name = "Manual 09 - Teste IMU")
public class TesteIMU extends LinearOpMode {

    private IMU imu;

    @Override
    public void runOpMode() {
        imu = hardwareMap.get(IMU.class, "imu");

        // Ajuste a orientação conforme a posição real do Control Hub no robô.
        IMU.Parameters parameters = new IMU.Parameters(
                new RevHubOrientationOnRobot(
                        RevHubOrientationOnRobot.LogoFacingDirection.UP,
                        RevHubOrientationOnRobot.UsbFacingDirection.FORWARD
                )
        );

        imu.initialize(parameters);

        telemetry.addData("Status", "IMU inicializada");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.a) {
                imu.resetYaw();
            }

            double yaw = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
            double pitch = imu.getRobotYawPitchRollAngles().getPitch(AngleUnit.DEGREES);
            double roll = imu.getRobotYawPitchRollAngles().getRoll(AngleUnit.DEGREES);

            telemetry.addData("Yaw", yaw);
            telemetry.addData("Pitch", pitch);
            telemetry.addData("Roll", roll);
            telemetry.addLine("Pressione A para zerar o Yaw");
            telemetry.update();
        }
    }
}
