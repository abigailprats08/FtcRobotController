package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

public class StorageWheel {
    ElapsedTime time = new ElapsedTime();

    private Servo storageWheelRotation, storageWheelFlipper;
    int storageCounter = 0;

    public void init(HardwareMap hwMap) {
        storageWheelRotation = hwMap.get(Servo.class, "storage_wheel_servo");
        storageWheelFlipper = hwMap.get(Servo.class, "storage_flipper_servo");

    }

    public void setStorageWheelAngle(double rotationAngle) {
        storageWheelRotation.setPosition(rotationAngle);

    }

    public void flipper(double flipperAngle) {
        storageWheelFlipper.setPosition(flipperAngle);
    }

    public void launchSequence(boolean launchSequenceActivated) {
        //round one firing sequence

        if (launchSequenceActivated && storageCounter == 0) {
            storageWheelRotation.setPosition(0.02);
            time.reset();
            storageCounter = storageCounter + 1;

        }
        if (time.seconds() >= 1.0 && storageCounter == 1) {
            storageWheelFlipper.setPosition(0.66);
            time.reset();
            storageCounter = storageCounter + 1;

        } if (time.seconds() >= 0.5 && storageCounter == 2) {
            storageWheelFlipper.setPosition(0.51);
            time.reset();
            storageCounter = storageCounter + 1;

        }

        //round two firing sequence

        if (time.seconds() >= 0.5 && storageCounter == 3) {
            storageWheelRotation.setPosition(0.35);
            time.reset();
            storageCounter = storageCounter + 1;

        }
        if (time.seconds() >= 1.0 && storageCounter == 4) {
            storageWheelFlipper.setPosition(0.66);
            time.reset();
            storageCounter = storageCounter + 1;

        }
        if (time.seconds() >= 0.5 && storageCounter == 5) {
            storageWheelFlipper.setPosition(0.51);
            time.reset();
            storageCounter = storageCounter + 1;

        }

        //round three firing sequence

        if (time.seconds() >= 0.5 && storageCounter == 6) {
            storageWheelRotation.setPosition(0.7);
            time.reset();
            storageCounter = storageCounter + 1;

        }
        if (time.seconds() >= 1.0 && storageCounter == 7) {
            storageWheelFlipper.setPosition(0.66);
            time.reset();
            storageCounter = storageCounter + 1;

        }
        if (time.seconds() >= 0.5 && storageCounter == 8) {
            storageWheelFlipper.setPosition(0.51);
            time.reset();
            storageCounter = storageCounter + 1;

        }

        //round four firing sequence

        if (time.seconds() >= 0.5 && storageCounter == 9) {
            storageWheelRotation.setPosition(1.0);
            time.reset();
            storageCounter = storageCounter + 1;

        }
        if (time.seconds() >= 1.0 && storageCounter == 10) {
            storageWheelFlipper.setPosition(0.66);
            time.reset();
            storageCounter = storageCounter + 1;

        }
        if (time.seconds() >= 0.5 && storageCounter == 11) {
            storageWheelFlipper.setPosition(0.51);
            time.reset();
            storageCounter = 0;

        }
    }

}
