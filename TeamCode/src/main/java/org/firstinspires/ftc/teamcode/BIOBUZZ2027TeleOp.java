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
        if ()

    }

}
//testing pushing to origin, pay no attention to this comment