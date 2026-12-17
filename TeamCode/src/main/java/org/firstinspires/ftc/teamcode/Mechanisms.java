package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;
@Disabled
public class Mechanisms {

    private DcMotor rightDriveMotor1, leftDriveMotor1, intakeMotor1;
    private CRServo leftIntakeServo1, rightIntakeServo1;
    private Servo storageWheelServo1;

    public void init(HardwareMap hwMap) {
        rightDriveMotor1 = hwMap.get(DcMotor.class, "right_drive_motor");
        leftDriveMotor1 = hwMap.get(DcMotor.class, "left_drive_motor");
        intakeMotor1 = hwMap.get(DcMotor.class, "intake");
        leftIntakeServo1 = hwMap.get(CRServo.class, "left_intake_servo");
        rightIntakeServo1 = hwMap.get(CRServo.class, "right_intake_servo");
        storageWheelServo1 = hwMap.get(Servo.class, "storage_wheel_servo");

        leftDriveMotor1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightDriveMotor1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intakeMotor1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        leftDriveMotor1.setDirection(DcMotor.Direction.FORWARD);
        rightDriveMotor1.setDirection(DcMotor.Direction.REVERSE);
        rightIntakeServo1.setDirection(DcMotorSimple.Direction.FORWARD);
        leftIntakeServo1.setDirection(DcMotorSimple.Direction.REVERSE);

        leftDriveMotor1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightDriveMotor1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intakeMotor1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        leftIntakeServo1.setPower(0);
        rightIntakeServo1.setPower(0);

    }

    public void intake(double intakePower) {
        intakeMotor1.setPower(intakePower);
        leftIntakeServo1.setPower(intakePower);
        rightIntakeServo1.setPower(intakePower);

    }
    public void drive(double throttle, double spin) {
        double leftPower = throttle + spin;
        double rightPower = throttle - spin;
        leftPower = Range.clip(throttle + spin, -1.0, 1.0);
        rightPower = Range.clip(throttle - spin, -1.0, 1.0);

        leftDriveMotor1.setPower(leftPower);
        rightDriveMotor1.setPower(rightPower);

    }
}
