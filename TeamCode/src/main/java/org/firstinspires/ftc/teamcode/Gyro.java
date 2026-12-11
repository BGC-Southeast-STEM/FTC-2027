
package org.firstinspires.ftc.teamcode;

import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;


public class Gyro {
    private IMU gyro;
    private static final double YAW_OFFSET = 0.0;
    double yawAngle;

    public void init(HardwareMap hardware) {
        gyro = hardware.get(IMU.class, "imu");
        gyro.initialize(new IMU.Parameters(new RevHubOrientationOnRobot(RevHubOrientationOnRobot.LogoFacingDirection.UP, RevHubOrientationOnRobot.UsbFacingDirection.LEFT)));
        gyro.resetYaw();
    }
    public void periodic(TelemetryManager telemetry){
        yawAngle = gyro.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES) + YAW_OFFSET;
        telemetry.addData("yaw",yawAngle);
    }

    public double getYawAngle(){
        return yawAngle;
    }
}




