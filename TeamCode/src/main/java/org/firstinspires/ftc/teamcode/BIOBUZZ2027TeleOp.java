package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.mechanisms.ArcadeDrive;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.StorageWheel;

@TeleOp
public class BIOBUZZ2027TeleOp extends OpMode {
    ArcadeDrive arcadeDrive = new ArcadeDrive();
    Intake intake = new Intake();
    StorageWheel storageWheel = new StorageWheel();
    ElapsedTime flipperTime = new ElapsedTime();

    double throttle, spin;
    double intakePower;
    // variable called intakePower is for the intake input on driver 1 controller
    double rotationAngle;
    boolean flipperActivated = false;
    boolean launchSequenceActivated;
    double flipperAngle;

    @Override
    public void init() {
        arcadeDrive.init(hardwareMap);
        intake.init(hardwareMap);
        storageWheel.init(hardwareMap);

        telemetry.addData("Status", "Initialized");
    }

    @Override
    public void loop() {
        //arcade drive controls
        throttle = -gamepad1.left_stick_y;
        spin = gamepad1.right_stick_x;

        arcadeDrive.drive(throttle, spin);

        //intake controls
        intakePower = gamepad1.right_trigger - gamepad1.left_trigger;

        intake.intake(intakePower);

        //storage wheel controls
        if (gamepad2.a) {
            rotationAngle = 0.02;

        } else if (gamepad2.x) {
            rotationAngle = 0.35;

        } else if (gamepad2.y) {
            rotationAngle = 0.7;

        } else if (gamepad2.b) {
            rotationAngle = 1;

        }

        storageWheel.setStorageWheelAngle(rotationAngle);

        //flipper controls
        if (!flipperActivated) {
            flipperAngle = 0.51;

        } if (gamepad2.dpad_up) {
            flipperAngle = 0.66;
            flipperActivated = true;
            flipperTime.reset();

        } if (flipperActivated && flipperTime.seconds() >= 0.5) {
            flipperAngle = 0.51;
            flipperActivated = false;

        }

        telemetry.addData("flipper activated", flipperActivated);
        telemetry.addData("flipper time", flipperTime);

        storageWheel.flipper(flipperAngle);

        //launch sequence controls
        //if (gamepad2.left_trigger > 0.5) {
            //launchSequenceActivated = true;
        //}

        //storageWheel.launchSequence(launchSequenceActivated);

    }

}
//testing pushing to origin, pay no attention to this comment