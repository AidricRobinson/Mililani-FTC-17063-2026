
package org.firstinspires.ftc.teamcode.Subsystems;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.PIDController;
import org.firstinspires.ftc.teamcode.PIDControllerShooter;

public class FlowerSubsystem {
    //false comment used to check if the github is linked :D
    DcMotorEx flowerMotor;
    PIDController pidController = new PIDController(0, 0, 0, .25);

    public FlowerSubsystem(OpMode opMode){
        flowerMotor = opMode.hardwareMap.get(DcMotorEx.class,"flowerMotor");
        flowerMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);

    }

    public void setFlowerPower(double power)
    {
//        int rotation = (int) (28/3); //test how far to turn
//        int start = flowerMotor.getCurrentPosition();
//        int end = start + rotation;
//
//        while(true)
//        {
//            flowerMotor.setPower(.25);
//            if(flowerMotor.getCurrentPosition() >= end)
//            {
//                break;
//            }
//        }


        flowerMotor.setPower(power);
    }
    public double getFlowerEncoder(){
        return flowerMotor.getCurrentPosition();
    }

    public void shutdown()
    {
        flowerMotor.setPower(0);
    }
}
