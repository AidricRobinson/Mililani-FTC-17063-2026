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
import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Subsystems.FeederSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.FlowerSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.FlywheelSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.MecanumDriveSubsystem;

@Autonomous(name = "AutoSupportFlower", group = "LinearOpMode")
public class AutoSupportFlower extends LinearOpMode {
    private FeederSubsystem feederSubsystem;
    private FlowerSubsystem flowerSubsystem;
    private FlywheelSubsystem flywheelSubsystem;
    private IntakeSubsystem intakeSubsystem;
    private MecanumDriveSubsystem mecanumDriveSubsystem;

    private EncoderDriveCommand encoderDriveCommand;
    private EncoderFeederCommand encoderFeederCommand;
    private EncoderFlowerCommand encoderFlowerCommand;
    private EncoderFlywheelCommand encoderFlywheelCommand;
    private EncoderStrafingCommand encoderStrafingCommand;
    private EncoderTurningCommand encoderTurningCommand;
    private EncoderIntakeCommand encoderIntakeCommand;

    private EncoderShooterCommand encoderShooterCommand;
    private ElapsedTime elapsedTime;

    //add limelight when/if we get to it
    @Override
    public void runOpMode() {
        elapsedTime = new ElapsedTime();

        flywheelSubsystem = new FlywheelSubsystem(this);
        mecanumDriveSubsystem = new MecanumDriveSubsystem(this.hardwareMap, this);
        feederSubsystem = new FeederSubsystem(this);
        flowerSubsystem = new FlowerSubsystem(this);
        intakeSubsystem = new IntakeSubsystem(this);


        encoderFeederCommand = new EncoderFeederCommand(feederSubsystem, elapsedTime);
        encoderDriveCommand = new EncoderDriveCommand(mecanumDriveSubsystem, this, telemetry, elapsedTime);
        encoderFlywheelCommand = new EncoderFlywheelCommand(flywheelSubsystem, elapsedTime);
        encoderStrafingCommand = new EncoderStrafingCommand(mecanumDriveSubsystem, this, telemetry, elapsedTime);
        encoderTurningCommand = new EncoderTurningCommand(mecanumDriveSubsystem, this, telemetry);
        encoderIntakeCommand = new EncoderIntakeCommand(intakeSubsystem, elapsedTime);
        encoderFlowerCommand = new EncoderFlowerCommand(flowerSubsystem, elapsedTime);

        encoderShooterCommand = new EncoderShooterCommand(intakeSubsystem, feederSubsystem, flywheelSubsystem, elapsedTime, telemetry);

        ;

        waitForStart();
        //wait to shoot
        sleep(Constants.WaitTime.supportAutoWait);

        //shoot
        //        encoderFlywheelCommand.EncoderFlywheelOperate(.5);
        //        sleep(2000);
        //        encoderIntakeCommand.EncoderIntakeOperate(.45);
        //        encoderFeederCommand.encoderFeederOperate(1);
        //        sleep(5000);
        //        encoderFlywheelCommand.shutdown();
        //        encoderIntakeCommand.shutdown();
        //        encoderFeederCommand.shutdown();
        encoderShooterCommand.EncoderShooterOperate(5);

        //park
        encoderDriveCommand.EncoderDriveOperate(-10, "BACKWARD");
        sleep(250);
        encoderStrafingCommand.EncoderDriveOperate(-16, "LEFT");
        encoderFlowerCommand.encoderFlowerDown();
        encoderIntakeCommand.EncoderIntakeOperate(1);
        for (int i = 0; i < 4; i++) {
//            encoderDriveCommand.EncoderDriveOperatePowerTime(.75, .5, "Forward");
//            sleep(350);
//            encoderDriveCommand.EncoderDriveOperatePowerTime(.40, -.5, "Back");
            encoderDriveCommand.EncoderDriveOperatePowerTime(.4, .75, "Forward");
            sleep(300);
            encoderDriveCommand.EncoderDriveOperatePowerTime(.2, -.75, "Back");
        }
        encoderFlowerCommand.encoderFlowerUp();
        encoderIntakeCommand.shutdown();
        //        encoderStrafingCommand.EncoderDriveOperate(5, "RIGHT");
        //        encoderDriveCommand.EncoderDriveOperatePowerTime(2, .4, "Forward");
        //        encoderShooterCommand.EncoderShooterOperate(5);
        //        encoderDriveCommand.EncoderDriveOperate(-6, "BACKWARD");
        sleep(250);
        encoderDriveCommand.EncoderDriveOperate(-3, "Backward");
        //encoderStrafingCommand.EncoderDriveOperate(-60, "LEFT");
        encoderTurningCommand.EncoderTurningOperate(-90, "right");
        encoderDriveCommand.EncoderDriveOperate(-60, "Backward");
    }
}
