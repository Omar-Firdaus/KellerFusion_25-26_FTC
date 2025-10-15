package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp(name="Main", group="TeleOp")
public class Main extends LinearOpMode {
    //cool stuff
    private ElapsedTime runtime = new ElapsedTime();
    private Drivetrain drivetrain;

    @Override
    public void runOpMode() {
        drivetrain = new Drivetrain(hardwareMap);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();
        runtime.reset();

        while (opModeIsActive()) {
            double axial = -gamepad1.left_stick_y;  // forward/backward
            double lateral = gamepad1.left_stick_x; // strafe
            double yaw = gamepad1.right_stick_x;    // rotate

            drivetrain.drive(axial, lateral, yaw);

            telemetry.addData("Status", "Run Time: " + runtime.toString());
            telemetry.update();
        }

        drivetrain.stop();
    }
}
