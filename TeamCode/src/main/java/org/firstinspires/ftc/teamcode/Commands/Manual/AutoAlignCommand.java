package org.firstinspires.ftc.teamcode.Commands.Manual;

import com.qualcomm.robotcore.hardware.Gamepad;


import org.firstinspires.ftc.teamcode.Commands.Autonomous.EncoderTurningCommand;
import org.firstinspires.ftc.teamcode.PIDController;
import org.firstinspires.ftc.teamcode.Subsystems.MecanumDriveSubsystem;

public class AutoAlignCommand {
    Gamepad gamepad;

    MecanumDriveSubsystem mecanumDriveSubsystem;
    PIDController m_pidController;

    public AutoAlignCommand(Gamepad gamepad, MecanumDriveSubsystem mecanumDriveSubsystem) {
        this.gamepad = gamepad;

        this.mecanumDriveSubsystem = mecanumDriveSubsystem;

        this.m_pidController = new PIDController(0.05, 0, 0, 0.15);
    }


    public void EncoderTurningOperate(double degrees, String direction) {

        double setPoint = degrees;
        m_pidController.createSetPoint(setPoint);


        m_pidController.setProcessVariable(mecanumDriveSubsystem.getYaw());


        double powerOutput = m_pidController.getOutput();
        mecanumDriveSubsystem.setLeftFrontPower(-powerOutput);
        mecanumDriveSubsystem.setLeftBackPower(-powerOutput);
        mecanumDriveSubsystem.setRightFrontPower(powerOutput);
        mecanumDriveSubsystem.setRightBackPower(powerOutput);

        if (Math.abs(m_pidController.getError()) < 10) {
            mecanumDriveSubsystem.shutdown();
        }

    }

    public void operate()
    {
        if (gamepad.dpad_right)
        {
            double degrees = mecanumDriveSubsystem.getYaw();
            degrees %= 360;
//            if(degrees <= 90)
//            {
//                degrees = 90 - degrees;
//            }
//            else if(degrees <= 180)
//            {
//                degrees = degrees - 90;
//                degrees = -degrees;
//            }
//            else if(degrees <= 270)
//            {
//                degrees = degrees - 180;
//            }
//            else
//            {
//                degrees += 90;
//                degrees %= 360;
//                degrees = 90 - degrees;
//            }

            double difference = 90 - degrees;
            if (difference > 180) {
                difference -= 360;
            } else if (difference < 180) {
                difference += 360;
                difference %= 360;
            }

            EncoderTurningOperate(degrees, "idk");
        }

        if (gamepad.dpad_left) {
            double degrees = mecanumDriveSubsystem.getYaw();
            degrees %= 360;
            double difference = 270 - degrees;
            if (difference > 180) {
                difference -= 360;
            } else if (difference < -180) {
                difference += 360;
                difference %= 360;
            }
            EncoderTurningOperate(degrees, "idk");
        }

    }
    public void shutdown()
    {
        mecanumDriveSubsystem.shutdown();
    }
}
