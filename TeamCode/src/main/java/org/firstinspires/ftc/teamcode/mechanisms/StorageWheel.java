package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class StorageWheel {
    private Servo storageWheelRotation, storageWheelFlipper;

    public void init(HardwareMap hwMap) {
        storageWheelRotation = hwMap.get(Servo.class, "storage_wheel_servo");
        storageWheelFlipper = hwMap.get(Servo.class, "storage_flipper_servo");

    }

    public void setStorageWheelAngle(double rotationAngle) {
        storageWheelRotation.setPosition(rotationAngle);

    }

    public void flipper(boolean flipperActivated) {
        if (flipperActivated) {
            storageWheelFlipper.setPosition(0.2);

        } else {
            storageWheelRotation.setPosition(0.0);

        }
    }

}
