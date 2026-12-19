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
    private boolean wyButtonPressed = false;
    private boolean yButtonPressed = false;

    @Override
    public void init() {
        arcadeDrive.init(hardwareMap);
        intake.init(hardwareMap);
        storageWheel.init(hardwareMap);

        telemetry.addData("Status", "Initialized");
    }

    @Override
    public void loop() {

        //CHANGE THIS CODE LATER TO GAMEPAD 2
        //y button boolean test
        if (gamepad1.y && !wyButtonPressed) {
            yButtonPressed = true;
        }
        wyButtonPressed = gamepad1.y;

        //arcade drive controls
        throttle = -gamepad1.left_stick_y;
        spin = gamepad1.right_stick_x;

        arcadeDrive.drive(throttle, spin);

        //intake controls
        intakePower = gamepad1.right_trigger - gamepad1.left_trigger;

        intake.intake(intakePower);

        //storage wheel controls
        if (gamepad2.a) {
            rotationAngle = 0.0;

        } else if (gamepad2.x) {
            rotationAngle = 0.9;


        } else if (gamepad2.y) {
            rotationAngle = 0.6;

        }
        //rotationAngle = 0.6;

        else if (gamepad2.b) {
            rotationAngle = 0.3;

        }
        storageWheel.setStorageWheelAngle(rotationAngle);


        //flipper controls
        // flipperActivated = gamepad2.dpad_up;

        //storageWheel.flipper(flipperActivated);

        //launch sequence controls
        if (gamepad2.left_trigger > 0.5) {
            launchSequenceActivated = true;
        }

        //storageWheel.launchSequence(launchSequenceActivated);

    }

}
//testing pushing to origin, pay no attention to this comment