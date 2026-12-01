package org.firstinspires.ftc.teamcode.Commands.Manual;

import static java.lang.Thread.sleep;

import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.Subsystems.FlowerSubsystem;

public class FlowerCommand {
    FlowerSubsystem flowerSubsystem;
    boolean toggle = true;
    boolean toggley = true;

    Gamepad gamepad;
    public FlowerCommand(FlowerSubsystem flowerSubsystem, Gamepad gamepad){
        this.flowerSubsystem = flowerSubsystem;
        this.gamepad = gamepad;
    }
    public void operate(){
        if(gamepad.a && toggley)
        {
            flowerSubsystem.runUp();
            toggley = false;
        }
        else if (!gamepad.a && !toggley) {
            toggley = true;
            flowerSubsystem.shutdown();
        }


        if(gamepad.b && toggle)
        {
            flowerSubsystem.runUp();
            toggle = false;
        }
        else if (!gamepad.b && !toggle) {
            toggle = true;
        }

    }
    public void shutdown(){
        flowerSubsystem.shutdown();
    }
}
