package org.firstinspires.ftc.teamcode.Commands.Manual;

import static java.lang.Thread.sleep;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.sun.tools.javac.comp.Flow;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.PIDController;
import org.firstinspires.ftc.teamcode.PIDControllerShooter;
import org.firstinspires.ftc.teamcode.Subsystems.FlowerSubsystem;

public class FlowerCommand {
    FlowerSubsystem flowerSubsystem;
    boolean toggle = true;
    boolean toggley = true;

    Gamepad gamepad;
    Gamepad gamepad1;


    PIDController pidController = new PIDController(.002, 0, 0, .2);

    public FlowerCommand(FlowerSubsystem flowerSubsystem, Gamepad gamepad, Gamepad gamepad1) {
        this.flowerSubsystem = flowerSubsystem;
        this.gamepad = gamepad;
        this.gamepad1 = gamepad1;

//        pidController.createSetPoint(0);
    }
        public void operate (){
//        telemetry.addData("flower encoder: ", flowerSubsystem.getFlowerEncoder());
//        telemetry.update();
//        pidController.setProcessVariable(flowerSubsystem.getFlowerEncoder());
//        if (Math.abs(pidController.getError()) >= 3) {
//            // pid action
//            flowerSubsystem.setPower(pidController.getOutput());
//        } else {
//            flowerSubsystem.setPower(0);
//        }


            if (gamepad.a || gamepad1.a) {
//            pidController.createSetPoint(110);
                flowerSubsystem.setFlowerPower(.6);
            }
            else if (gamepad.b || gamepad1.b) {
//            pidController.createSetPoint(0);

                flowerSubsystem.setFlowerPower(-.7);


//        }
//        if((gamepad.a || gamepad1.a)&& toggley)
//        {
//
//            toggley = false;
//        }
//        else if (!gamepad.a && !toggley) {
//            toggley = true;
//            flowerSubsystem.shutdown();
//        }
//
//
//        if((gamepad.b || gamepad1.b) && toggle)
//        {
//
//            toggle = false;
//        }
//        else if (!gamepad.b && !toggle) {
//            toggle = true;
//        }



            }
            else {
                flowerSubsystem.shutdown();
            }
        }

        public void shutdown () {
            flowerSubsystem.shutdown();
        }

    }

