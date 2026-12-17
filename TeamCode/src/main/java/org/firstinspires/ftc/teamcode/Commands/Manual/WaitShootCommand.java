package org.firstinspires.ftc.teamcode.Commands.Manual;

import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.PIDController;
import org.firstinspires.ftc.teamcode.PIDControllerShooter;
import org.firstinspires.ftc.teamcode.Subsystems.FeederSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.FlywheelSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;

public class WaitShootCommand {

    FlywheelSubsystem flywheelSubsystem;

    FeederSubsystem feederSubsystem;
    PIDControllerShooter pidControllerShooter;
    Gamepad gamepad;
    IntakeSubsystem intakeSubsystem;

    boolean toggle;
    public WaitShootCommand( FlywheelSubsystem flywheelSubsystem, FeederSubsystem feederSubsystem, Gamepad gamepad, IntakeSubsystem intakeSubsystem)
    {

        this.flywheelSubsystem = flywheelSubsystem;

        pidControllerShooter = new PIDControllerShooter(0.0025, 0.00019, .002);
        this.feederSubsystem = feederSubsystem;
        this.gamepad = gamepad;
        this.intakeSubsystem = intakeSubsystem;
        toggle = true;

    }

    public void Operate()
    {
        pidControllerShooter.createSetPoint(2550);
        pidControllerShooter.setProcessVariable(flywheelSubsystem.getRPM());
        if(gamepad.dpad_left)
        {
            flywheelSubsystem.setFlywheelPower(pidControllerShooter.getOutput());
            if (Math.abs(pidControllerShooter.getError()) <= 150) {
                toggle = true;
            }
            else if(pidControllerShooter.getError() >= 1000)
            {
                toggle = false;
            }
            if(toggle)
            {
                feederSubsystem.setPower(.75);
                intakeSubsystem.setPower(.7);
            }
        }
    }
    public void shutdown()
    {
        flywheelSubsystem.shutdown();
        intakeSubsystem.shutdown();
        feederSubsystem.shutdown();
    }
}
