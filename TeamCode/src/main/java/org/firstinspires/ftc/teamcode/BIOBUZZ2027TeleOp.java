package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.ArcadeDrive;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.StorageWheel;

@TeleOp
public class BIOBUZZ2027TeleOp extends OpMode {
    ArcadeDrive arcadeDrive = new ArcadeDrive();
    Intake intake = new Intake();
    StorageWheel storageWheel = new StorageWheel();

    double throttle, spin;
    double intakePower;
    // variable called intakePower is for the intake input on driver 1 controller
    double rotationAngle;
    boolean flipperActivated;
    boolean launchSequenceActivated;
    private double yTargetPosition = 0.0;
    private double xTargetPosition = 0.0;
    private double aTargetPosition = 0.0;
    private double bTargetPosition = 0.0;

    @Override
    public void init() {
        arcadeDrive.init(hardwareMap);
        intake.init(hardwareMap);
        storageWheel.init(hardwareMap);

        telemetry.addData("Status", "Initialized");
    }

    @Override
    public void loop() {
        //target position variable tweaks
        if (gamepad2.dpad_up) {
            yTargetPosition += 0.1;

        }
        telemetry.addData("target servo position", yTargetPosition);
        if (gamepad2.dpad_left) {
            xTargetPosition += 0.1;

        }
        telemetry.addData("target servo position", xTargetPosition);
        if (gamepad2.dpad_down) {
            aTargetPosition += 0.1;

        }
        telemetry.addData("target servo position", aTargetPosition);
        if (gamepad2.dpad_right) {
            bTargetPosition += 0.1;

        }
        telemetry.addData("target servo position", bTargetPosition);

        //arcade drive controls
        throttle = -gamepad1.left_stick_y;
        spin = gamepad1.right_stick_x;

        arcadeDrive.drive(throttle, spin);

        //intake controls
        intakePower = gamepad1.right_trigger - gamepad1.left_trigger;

        intake.intake(intakePower);

        //storage wheel controls
        if (gamepad2.a) {
            rotationAngle = 0.0 + aTargetPosition;

        } else if (gamepad2.x) {
            rotationAngle = 0.9 + xTargetPosition;


        } else if (gamepad2.y) {
            rotationAngle = 0.6 + yTargetPosition;

        } else if (gamepad2.b) {
            rotationAngle = 0.3 + bTargetPosition;

        }

        storageWheel.setStorageWheelAngle(rotationAngle);

        //flipper controls
        //flipperActivated = gamepad2.dpad_up;

        //storageWheel.flipper(flipperActivated);

        //launch sequence controls
        if (gamepad2.left_trigger > 0.5) {
            launchSequenceActivated = true;
        }

        storageWheel.launchSequence(launchSequenceActivated);

    }

}
//testing pushing to origin, pay no attention to this comment