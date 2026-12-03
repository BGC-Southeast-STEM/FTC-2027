package org.firstinspires.ftc.teamcode;

import com.bylazar.panels.Panels;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;
@Autonomous(name="Basic Auto OpMode", group="Linear OpMode")
public class BasicAutoOpMode extends LinearOpMode {



    @Override
    public void runOpMode() {
        Robot.init(this);

        waitForStart();
        Robot.auto.moveStraight(-0.01);
        Robot.auto.shootPreloads();
        Robot.auto.moveStraight(-2.75);
        Robot.auto.turn(true, 90);
        Robot.auto.moveStraight(-1.45);


    }}
