package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name="Partner", group="Linear OpMode")
public class PartnerAuto extends LinearOpMode {



    @Override
    public void runOpMode() {
        Robot.init(this);

        waitForStart();
        Robot.auto.moveStraight(-0.01);
        Robot.auto.turn(false, 20);
        Robot.auto.shootPreloads();
        Robot.auto.turn(true, 40);
        Robot.auto.moveStraight(-2.55);
       // Robot.auto.turn(true);
        // Robot.auto.moveStraight(-1.45);


    }}
