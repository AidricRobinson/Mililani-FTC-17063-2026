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

@Autonomous(name = "AutoShootGardenShootPark", group = "LinearOpMode")
public class AutoShootGardenShootPark extends LinearOpMode {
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
        /*shoot*/
        encoderShooterCommand.EncoderShooterOperate(6);
        /* intake from garden & park*/
        encoderDriveCommand.EncoderDriveOperate(-12, "BACKWARD");
        sleep(200);
        encoderStrafingCommand.EncoderStrafeOperatePowerTime(2.5, .6,"RIGHT" );
        sleep(200);
        encoderIntakeCommand.EncoderIntakeOperate(1);
        //encoderDriveCommand.EncoderDriveOperatePowerTime(3, .4, "FORWARD");
        encoderDriveCommand.EncoderDriveOperatePowerTime(3, .3, "FORWARD");
        //encoderTurningCommand.EncoderTurningOperate(20, "Right");
        encoderTurningCommand.EncoderTurningOperate(50, "Right");

        //dreams
        encoderTurningCommand.EncoderTurningOperate(-120, "Left");
        encoderTurningCommand.EncoderTurningOperate(-100, "Left");
        encoderStrafingCommand.EncoderStrafeOperatePowerTime(.6, -.5, "Left");
        encoderDriveCommand.EncoderDriveOperatePowerTime(.6, -.5, "Backward");
        encoderStrafingCommand.EncoderDriveOperate(48, "Right");
        sleep(200);
        //encoderDriveCommand.EncoderDriveOperate(144, "Forward");
        encoderDriveCommand.EncoderDriveOperatePowerTime(3, 1, "pls spee");
        encoderStrafingCommand.EncoderStrafeOperatePowerTime(.4, -.4, "Left");
        encoderShooterCommand.EncoderShooterOperate(6);

        //park
        //encoderDriveCommand.EncoderDriveOperate(-14, "BACKWARD");
        encoderDriveCommand.EncoderDriveOperate(-30, "BACKWARD");
        encoderStrafingCommand.EncoderDriveOperate(-60, "LEFT");


        sleep(200);
        encoderIntakeCommand.shutdown();

        //encoderStrafingCommand.EncoderDriveOperate(-8,"LEFT" );
        encoderStrafingCommand.EncoderDriveOperate(-8,"LEFT" );
        sleep(200);
        encoderDriveCommand.EncoderDriveOperate(-96,"BACKWARD" );


    }
}
