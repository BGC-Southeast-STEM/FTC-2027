package org.firstinspires.ftc.teamcode;

import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Range;

public class Drivetrain {
    private final DcMotor leftMotor;
    private final DcMotor rightMotor;
    public boolean isTankDrive = true;

    // 28 ticks per motor rev
    // 20:1 gearbox
    // 0.09 meter wheel diameter
    private static final double TICKS_PER_METER = (28 * 20) / (0.09 * Math.PI);

    public Drivetrain(HardwareMap hw) {
        // Initialize the hardware variables. Note that the strings used here as parameters
        // to 'get' must correspond to the names assigned during the robot configuration
        // step (using the FTC Robot Controller app on the phone).
        leftMotor  = hw.get(DcMotor.class, "left_drive");
        rightMotor = hw.get(DcMotor.class, "right_drive");

        // To drive forward, most robots need the motor on one side to be reversed, because the axles point in opposite directions.
        // Pushing the left stick forward MUST make robot go forward. So adjust these two lines based on your first test drive.
        // Note: The settings here assume direct drive on left and right wheels.  Gear Reduction or 90 Deg drives may require direction flips
        leftMotor.setDirection(DcMotor.Direction.REVERSE);
        rightMotor.setDirection(DcMotor.Direction.FORWARD);

        leftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void tankDrive(double left, double right) {
        // Send calculated power to wheels
        // finn and sara were here
        leftMotor.setPower(left);
        rightMotor.setPower(right);
    }

    public void arcadeDrive(double drive, double turn) {
        double leftPower  = Range.clip(drive - turn * .45, -1.0, 1.0) ;
        double rightPower = Range.clip(drive + turn * .45, -1.0, 1.0) ;
        tankDrive(leftPower, rightPower);
    }

    public void periodic(TelemetryManager telemetry) {
        telemetry.addData("Left Distance [m]", getLeftDistanceMeters());
        telemetry.addData("Right Distance [m]", getRightDistanceMeters());
    }

    public void resetPostion() {
        leftDistanceZero = leftMotor.getCurrentPosition() / TICKS_PER_METER;
        rightDistanceZero = rightMotor.getCurrentPosition() / TICKS_PER_METER;
    }

    private double leftDistanceZero=0;
    private double rightDistanceZero=0;


    public double getLeftDistanceMeters() {
        return leftMotor.getCurrentPosition() / TICKS_PER_METER-leftDistanceZero;
    }

    public double getRightDistanceMeters() {
        return rightMotor.getCurrentPosition() / TICKS_PER_METER-rightDistanceZero;
    }

}
