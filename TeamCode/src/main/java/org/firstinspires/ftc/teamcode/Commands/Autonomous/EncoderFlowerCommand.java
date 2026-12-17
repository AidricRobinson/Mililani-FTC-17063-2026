package org.firstinspires.ftc.teamcode.Commands.Autonomous;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Subsystems.FlowerSubsystem;

public class EncoderFlowerCommand {
    FlowerSubsystem flowerSubsystem;
    ElapsedTime elapsedTime;
    double startTime;

    public EncoderFlowerCommand(FlowerSubsystem flowerSubsystem, ElapsedTime elapsedTime) {
        this.flowerSubsystem = flowerSubsystem;
        this.elapsedTime = elapsedTime;
    }

    public void encoderFlowerDown() {
        startTime = elapsedTime.milliseconds();
        while (elapsedTime.milliseconds() < startTime + 1000)//time is tbd
        {
            flowerSubsystem.setFlowerPower(1);
        }
    }

    public void encoderFlowerUp() {
        startTime = elapsedTime.milliseconds();
        while (elapsedTime.milliseconds() < startTime + 1000)//time is tbd
        {
            flowerSubsystem.setFlowerPower(-1);

        }
    }

        public void shutdown()
        {
            flowerSubsystem.shutdown();
        }

}
