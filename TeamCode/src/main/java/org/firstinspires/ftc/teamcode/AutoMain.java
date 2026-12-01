package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Commands.Autonomous.EncoderDriveCommand;
import org.firstinspires.ftc.teamcode.Commands.Autonomous.EncoderFeederCommand;
import org.firstinspires.ftc.teamcode.Commands.Autonomous.EncoderFlowerCommand;
import org.firstinspires.ftc.teamcode.Commands.Autonomous.EncoderFlywheelCommand;
import org.firstinspires.ftc.teamcode.Commands.Autonomous.EncoderIntakeCommand;
import org.firstinspires.ftc.teamcode.Commands.Autonomous.EncoderShooterCommand;
import org.firstinspires.ftc.teamcode.Commands.Autonomous.EncoderStrafingCommand;
import org.firstinspires.ftc.teamcode.Commands.Autonomous.EncoderTurningCommand;
import org.firstinspires.ftc.teamcode.Subsystems.FeederSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.FlowerSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.FlywheelSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.MecanumDriveSubsystem;

@Autonomous(name = "AutoMain", group = "LinearOpMode")
public class AutoMain extends LinearOpMode {
    private FeederSubsystem feederSubsystem;
    //private FlowerSubsystem flowerSubsystem;
    private FlywheelSubsystem flywheelSubsystem;
    private IntakeSubsystem intakeSubsystem;
    private MecanumDriveSubsystem mecanumDriveSubsystem;

    private EncoderDriveCommand encoderDriveCommand;
    private EncoderFeederCommand encoderFeederCommand;
    //private EncoderFlowerCommand encoderFlowerCommand;
    private EncoderFlywheelCommand encoderFlywheelCommand;
    private EncoderStrafingCommand encoderStrafingCommand;
    private EncoderTurningCommand encoderTurningCommand;
    private EncoderIntakeCommand encoderIntakeCommand;
    private EncoderShooterCommand encoderShooterCommand;
    private ElapsedTime elapsedTime;

    //add limelight when/if we get to it
    @Override
    public void runOpMode()
    {
       elapsedTime = new ElapsedTime();

       flywheelSubsystem = new FlywheelSubsystem(this);
       mecanumDriveSubsystem = new MecanumDriveSubsystem(this.hardwareMap, this);
       feederSubsystem = new FeederSubsystem(this);
       //flowerSubsystem = new FlowerSubsystem(this);
       intakeSubsystem = new IntakeSubsystem(this);


       encoderShooterCommand = new EncoderShooterCommand(intakeSubsystem, feederSubsystem, flywheelSubsystem, elapsedTime, telemetry);
       encoderFeederCommand = new EncoderFeederCommand(feederSubsystem, elapsedTime);
       encoderDriveCommand = new EncoderDriveCommand(mecanumDriveSubsystem, this, telemetry, elapsedTime);
       encoderFlywheelCommand = new EncoderFlywheelCommand(flywheelSubsystem, elapsedTime);
       encoderStrafingCommand = new EncoderStrafingCommand(mecanumDriveSubsystem,this, telemetry, elapsedTime);
       encoderTurningCommand = new EncoderTurningCommand(mecanumDriveSubsystem,this, telemetry);
       encoderIntakeCommand = new EncoderIntakeCommand(intakeSubsystem, elapsedTime);

        waitForStart();

        //Initial shoot
        //encoderShooterCommand.EncoderShooterOperate(5);
//        encoderFlywheelCommand.EncoderFlywheelOperate(.53);
//        sleep(2000);
//        encoderIntakeCommand.EncoderIntakeOperate(.45);
//        encoderFeederCommand.encoderFeederOperate(1);
//        sleep(5000);
//        encoderFlywheelCommand.shutdown();
//        encoderIntakeCommand.shutdown();
//        encoderFeederCommand.shutdown();

//        //Move to garden
        //encoderDriveCommand.EncoderDriveOperate(-24, "BACKWARD");
        //encoderTurningCommand.EncoderTurningOperate(-63.43, "RIGHT");

//        encoderDriveCommand.EncoderDriveOperate(-12, "BACKWARD");
//        encoderTurningCommand.EncoderTurningOperate(-80, "RIGHT");
//
//
//
//
//        encoderFeederCommand.encoderFeederOperate(-0.25);
//        encoderIntakeCommand.EncoderIntakeOperate(1);
//        encoderDriveCommand.EncoderDriveOperate(45, "FORWARD");
//        encoderDriveCommand.EncoderDriveOperatePower(7, 2, "Forward");
//        sleep(3000);
//        encoderIntakeCommand.shutdown();


        //Initial shoot
        encoderShooterCommand.EncoderShooterOperate(5);
        encoderTurningCommand.EncoderTurningOperate(-90, "RIGHT");
        encoderStrafingCommand.EncoderStrafeOperatePowerTime(2, -.5, "LEFT");



        //Garden
        encoderFeederCommand.encoderFeederOperate(-0.25);
        encoderIntakeCommand.EncoderIntakeOperate(1);
        encoderDriveCommand.EncoderDriveOperate(25, "FORWARD");
        encoderDriveCommand.EncoderDriveOperatePowerTime(4, 0.25, "Forward");
        encoderIntakeCommand.shutdown();
        encoderFeederCommand.shutdown();


        //Move to shoot again
        encoderDriveCommand.EncoderDriveOperate(-12, "BACKWARD");
        encoderStrafingCommand.EncoderDriveOperate(12, "RIGHT");
        encoderTurningCommand.EncoderTurningOperate(101, "RIGHT");
        encoderDriveCommand.EncoderDriveOperate(124, "FORWARD");
        encoderTurningCommand.EncoderTurningOperate(169, "LEFT");
        encoderDriveCommand.EncoderDriveOperatePowerTime(3, 0.2, "BACKWARD");
//
//        //shoot
        encoderShooterCommand.EncoderShooterOperate(5);
//        encoderFlywheelCommand.EncoderFlywheelOperate(.5);
//        encoderFeederCommand.encoderFeederOperate(1);
//        sleep(2000);
//        encoderFeederCommand.shutdown();
//        encoderFlywheelCommand.shutdown();
//
//
//        /*park*/
        encoderDriveCommand.EncoderDriveOperate(-14, "BACKWARD");
        encoderStrafingCommand.EncoderDriveOperate(-60, "LEFT");


    }
}
