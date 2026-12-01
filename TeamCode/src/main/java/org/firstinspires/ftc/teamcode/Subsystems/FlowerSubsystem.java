
package org.firstinspires.ftc.teamcode.Subsystems;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
public class FlowerSubsystem {
    //false comment used to check if the github is linked :D
    DcMotorEx flowerMotor;

    public FlowerSubsystem(OpMode opMode){
        //flowerMotor = opMode.hardwareMap.get(DcMotorEx.class,"flowerMotor");

    }

    public void runDown()
    {
        flowerMotor.setPower(-0.1);
    }

    public void runUp()
    {
        flowerMotor.setPower(0.1);
    }

    public void shutdown()
    {
        flowerMotor.setPower(0);
    }
}
