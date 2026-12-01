package org.firstinspires.ftc.teamcode.Commands.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Subsystems.MecanumDriveSubsystem;
import org.firstinspires.ftc.teamcode.PIDController;

public class EncoderDriveCommand {
    MecanumDriveSubsystem mecanumDriveSubsystem;
    PIDController  m_PIDController;
    Telemetry telemetry;
    LinearOpMode m_LinearOpMode;

    ElapsedTime elapsedTime;
    public EncoderDriveCommand(MecanumDriveSubsystem mecanumDriveSubsystem, LinearOpMode linearOpMode, Telemetry telemetry, ElapsedTime elapsedTime){
        this.mecanumDriveSubsystem = mecanumDriveSubsystem;
        m_PIDController = new PIDController(0.0009/*kP tbd*/, 0 ,0 , .15) ;
        m_LinearOpMode = linearOpMode;
        this.elapsedTime = elapsedTime;
        this.telemetry = telemetry;

    }

    public void EncoderDriveOperate(double distance, String direction){
        int motorTarget = (int)(distance * Constants.EncoderConstants.kCOUNTS_PER_INCH);
            m_PIDController.createSetPoint(motorTarget + mecanumDriveSubsystem.encoderReading()[0]);

            while (m_LinearOpMode.opModeIsActive()){
                m_PIDController.setProcessVariable(mecanumDriveSubsystem.encoderReading()[0]);
                telemetry.addData("error:", m_PIDController.getError());
                telemetry.update();

                if(Math.abs(m_PIDController.getError()) < 10){
                    break;
                }

               double powerOutput = m_PIDController.getOutput();

                mecanumDriveSubsystem.setLeftBackPower(powerOutput);
                mecanumDriveSubsystem.setLeftFrontPower(powerOutput);
                mecanumDriveSubsystem.setRightBackPower(powerOutput);
                mecanumDriveSubsystem.setRightFrontPower(powerOutput);
            }
            mecanumDriveSubsystem.shutdown();
    }

    public void EncoderDriveOperatePower(double distance, double power, String direction){
        int motorTarget = (int)(distance * Constants.EncoderConstants.kCOUNTS_PER_INCH);
        m_PIDController.createSetPoint(motorTarget + mecanumDriveSubsystem.encoderReading()[0]);

        while (m_LinearOpMode.opModeIsActive()){
            m_PIDController.setProcessVariable(mecanumDriveSubsystem.encoderReading()[0]);
            telemetry.addData("Error", m_PIDController.getError());
            telemetry.update();

            if(Math.abs(m_PIDController.getError()) < 50){
                break;
            }


            double powerOutput = m_PIDController.getOutput() * power;
            mecanumDriveSubsystem.setLeftBackPower(powerOutput);
            mecanumDriveSubsystem.setLeftFrontPower(powerOutput);
            mecanumDriveSubsystem.setRightBackPower(powerOutput);
            mecanumDriveSubsystem.setRightFrontPower(powerOutput);
        }
        mecanumDriveSubsystem.shutdown();
    }

    public void EncoderDriveOperatePowerTime(double seconds, double power, String direction){
        double startTime = elapsedTime.seconds();
        double endTime = startTime + seconds;
        while (elapsedTime.seconds() < endTime){
            mecanumDriveSubsystem.setLeftBackPower(power);
            mecanumDriveSubsystem.setLeftFrontPower(power);
            mecanumDriveSubsystem.setRightBackPower(power);
            mecanumDriveSubsystem.setRightFrontPower(power);
        }
        mecanumDriveSubsystem.shutdown();
    }
    public void shutdown(){
        mecanumDriveSubsystem.shutdown();
    }
}