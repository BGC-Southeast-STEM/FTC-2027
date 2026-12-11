package org.firstinspires.ftc.teamcode;

import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.util.ElapsedTime;

public class Auto{
    private static final double DISTANCE_COMPENSATION = 1.13;// magic number that makes the distance work

    // Deliberately spelled wrong to avoid conflict with native yield
    private void yeild() {
        Robot.periodic();
    }

    public void shootPreloads(){
        ElapsedTime timer = new ElapsedTime();
        timer.reset();
        while (timer.seconds()<=10){
            while (timer.seconds()<=1.75){
                Robot.shooter.spinShoot(2500);
                yeild();
            }
            while (timer.seconds()<= 3.5){
                Robot.shooter.spinShoot(2500);
                Robot.uptake.spin(true);
                yeild();
            }
            while (timer.seconds() <=10 ) {
                Robot.shooter.spinShoot(2500);
                Robot.uptake.spin(true);
                Robot.intake.spin(1.0);
                yeild();
            }
        }

        Robot.shooter.spinShoot(0);
        Robot.uptake.spin(false);
        Robot.intake.spin(0.0);

    }

    public void turn(boolean left, double angle){
        double forward = Robot.gyro.getYawAngle();
        double turnAmount;
        double direction;
        if (left){
            direction = -1;
        }else{
            direction = 1;
        }
        do{
            Robot.drivetrain.tankDrive(0.25*direction, -0.25*direction);
           turnAmount = Robot.gyro.getYawAngle();

            TelemetryManager telemetry = PanelsTelemetry.INSTANCE.getTelemetry();
            telemetry.addData("turnAmount", turnAmount);
            telemetry.addData("forward", forward);
            telemetry.addData("State", "turn");

            yeild();

        }while( Math.abs(forward - turnAmount) <= Math.abs(angle));
        Robot.drivetrain.tankDrive(0,0);
    }

    public void moveStraight(double distanceMeters){
        double forward = Robot.gyro.getYawAngle();
        Robot.drivetrain.resetPostion();
        double distError;
        do {
            distError = distanceMeters/DISTANCE_COMPENSATION - Robot.drivetrain.getLeftDistanceMeters();
            double turnError = forward - Robot.gyro.getYawAngle();

            TelemetryManager telemetry = PanelsTelemetry.INSTANCE.getTelemetry();
            telemetry.addData("Left", Robot.drivetrain.getLeftDistanceMeters());
            telemetry.addData("Right", Robot.drivetrain.getRightDistanceMeters());
            telemetry.addData("DistErr", distError);
            telemetry.addData("TurnErr", turnError);
            telemetry.addData("State", "moveStraight");

            double driveSpeed = distError * 5;
            driveSpeed = Math.max(Math.min(driveSpeed, 0.5), -0.5);
            double turnSpeed = turnError * 0.3;
            turnSpeed = Math.max(Math.min(turnSpeed, 0.3), -0.3);

            Robot.drivetrain.arcadeDrive(driveSpeed, turnSpeed);

            yeild();
        } while (Math.abs(distError) >0.01);
        Robot.drivetrain.arcadeDrive(0,0);
    }
}
