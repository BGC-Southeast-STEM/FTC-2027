package org.firstinspires.ftc.teamcode;

//https://github.com/BGC-Southeast-STEM/FTC-2027/blob/cb43b5691cfab2318bcf2a0cf06fa640e985a13f/TeamCode/src/main/java/org/firstinspires/ftc/teamcode/DefaultOpMode.java#L99
// The Quick Brown Fox Jumps Over The Lazy Dog
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Robot {

    public static Drivetrain drivetrain;
    public static Intake intake;
    public static Shooter shooter;

    public static Uptake uptake;
    public static Camera camera;
    public static Gyro gyro;
    public static Gamepad driverController;

    public static Gamepad operatorController;

    public static Auto auto;

    private static boolean isInitialized = false;

    private static OpMode currentOpmode;

    public static void init(OpMode op){

        if (!isInitialized) {
            System.out.println("Running Init");
            // Create subsystems
            drivetrain = new Drivetrain();
            intake = new Intake();
            uptake = new Uptake();
            shooter = new Shooter();
            gyro = new Gyro();
            driverController = op.gamepad1;
            operatorController  = op.gamepad2;
            auto = new Auto();

            isInitialized = true;
        }

        drivetrain.init(op.hardwareMap);
        intake.init(op.hardwareMap);
        uptake.init(op.hardwareMap);
        shooter.init(op.hardwareMap);
        gyro.init(op.hardwareMap);

        currentOpmode = op;
    }

    public static void periodic() {


        TelemetryManager panels = PanelsTelemetry.INSTANCE.getTelemetry();
        shooter.periodic(panels);
        drivetrain.periodic(panels);
        gyro.periodic(panels);

        panels.update();
    }



}
