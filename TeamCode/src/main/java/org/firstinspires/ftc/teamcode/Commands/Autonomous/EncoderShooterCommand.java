package org.firstinspires.ftc.teamcode.Commands.Autonomous;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.PIDControllerShooter;
import org.firstinspires.ftc.teamcode.Subsystems.FeederSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.FlywheelSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;

public class EncoderShooterCommand {
    IntakeSubsystem intakeSubsystem;
    FeederSubsystem feederSubsystem;
    FlywheelSubsystem flywheelSubsystem;
    ElapsedTime elapsedTime;
    PIDControllerShooter pidControllerShooter;

    Telemetry telemetry;

    public EncoderShooterCommand(IntakeSubsystem intakeSubsystem, FeederSubsystem feederSubsystem, FlywheelSubsystem flywheelSubsystem, ElapsedTime elapsedTime, Telemetry telemetry)
    {
        this.intakeSubsystem = intakeSubsystem;
        this.feederSubsystem = feederSubsystem;
        this.flywheelSubsystem = flywheelSubsystem;
        this.elapsedTime = elapsedTime;
        this.telemetry = telemetry;
        this.pidControllerShooter = new PIDControllerShooter(0.0025, 0.00019, .002);
        pidControllerShooter.createSetPoint(2500);
    }
    public void EncoderShooterOperate(double seconds)
    {
        double startTime = elapsedTime.seconds();
        double endTime = startTime + seconds;

        while(elapsedTime.seconds() <= endTime)
        {

            pidControllerShooter.setProcessVariable(flywheelSubsystem.getRPM());
            flywheelSubsystem.setFlywheelPower(pidControllerShooter.getOutput());
            telemetry.addData("RPM: ", flywheelSubsystem.getRPM());
            telemetry.update();
            if (Math.abs(pidControllerShooter.getError()) <= 100) {
                feederSubsystem.setPower(.75);
                intakeSubsystem.setPower(.7);
            }
        }
        flywheelSubsystem.shutdown();
        intakeSubsystem.shutdown();
        feederSubsystem.shutdown();

    }

}
