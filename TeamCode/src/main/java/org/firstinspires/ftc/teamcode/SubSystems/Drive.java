package org.firstinspires.ftc.teamcode.SubSystems;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class Drive {
    private Gamepad gamepad;
    private MotorEx left, right;

    public void init(HardwareMap hardwareMap) {
        left = hardwareMap.get(MotorEx.class, "left");
        right = hardwareMap.get(MotorEx.class, "right");

        left.setInverted(true);
        left.setRunMode(Motor.RunMode.RawPower);
        right.setRunMode(Motor.RunMode.RawPower);
    }

    public void run() {
        double leftStick = getLeftStick();
        double rightStick = getRightStick();

        double[] powers = calculate(leftStick, rightStick);

        left.set(powers[0]);
        right.set(powers[1]);
    }
    public double[] calculate(double leftStick, double rightStick) {
        double leftPower = leftStick + rightStick;
        double rightPower = leftStick - rightStick;

        // Normalize so |power| <= 1
        double max = Math.max(Math.abs(leftPower), Math.abs(rightPower));
        if (max > 1.0) {
            leftPower /= max;
            rightPower /= max;
        }

        return new double[]{leftPower, rightPower};
    }
    public double getLeftStick() {
        return -gamepad.left_stick_y;
    }
    public double getRightStick(){
        return gamepad.right_stick_x;
    }


}
