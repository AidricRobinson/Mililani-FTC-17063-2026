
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
        int rotation = (int) (28/3); //test how far tung thingy tugn gop
        int start = flowerMotor.getCurrentPosition();
        int end = start + rotation;

        while(true)
        {
            flowerMotor.setPower(.1);
            if(flowerMotor.getCurrentPosition() == end)
            {
                break;
            }
        }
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
