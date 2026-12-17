package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class StorageWheel {
    private Servo storageWheelRotation, storageWheelFlicker;

    public void init(HardwareMap hwMap) {
        storageWheelRotation = hwMap.get(Servo.class, "storage_wheel_servo");
        storageWheelFlicker = hwMap.get(Servo.class, "storage_flicker_servo");

    }

    public void setStorageWheelRotation(double rotationAngle) {
        storageWheelRotation.setPosition(rotationAngle);

    }

}
