package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Commands.Autonomous.EncoderDriveCommand;
import org.firstinspires.ftc.teamcode.Commands.Autonomous.EncoderFeederCommand;
import org.firstinspires.ftc.teamcode.Commands.Autonomous.EncoderFlywheelCommand;
import org.firstinspires.ftc.teamcode.Commands.Autonomous.EncoderIntakeCommand;
import org.firstinspires.ftc.teamcode.Commands.Autonomous.EncoderShooterCommand;
import org.firstinspires.ftc.teamcode.Commands.Autonomous.EncoderStrafingCommand;
import org.firstinspires.ftc.teamcode.Commands.Autonomous.EncoderTurningCommand;
import org.firstinspires.ftc.teamcode.Subsystems.FeederSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.FlywheelSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.MecanumDriveSubsystem;

@Autonomous(name = "AutoMainish", group = "LinearOpMode")
public class AutoMainish extends LinearOpMode {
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
        encoderShooterCommand.EncoderShooterOperate(5);
        encoderTurningCommand.EncoderTurningOperate(-90, "RIGHT");
        encoderStrafingCommand.EncoderStrafeOperatePowerTime(2, -.5, "LEFT");




        encoderFeederCommand.encoderFeederOperate(-0.25);
        encoderIntakeCommand.EncoderIntakeOperate(1);
        encoderDriveCommand.EncoderDriveOperate(25, "FORWARD");
        encoderDriveCommand.EncoderDriveOperatePowerTime(4, 0.25, "Forward");
        encoderIntakeCommand.shutdown();
        encoderFeederCommand.shutdown();
//
//        //Move to park
        encoderDriveCommand.EncoderDriveOperate(-8, "BACKWARD");
        encoderStrafingCommand.EncoderDriveOperate(100,"RIGHT" );



    }
}
