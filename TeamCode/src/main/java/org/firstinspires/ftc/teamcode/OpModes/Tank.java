package org.firstinspires.ftc.teamcode.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.SubSystems.Drive;
import com.seattlesolvers.solverslib.util.TelemetryData;


@TeleOp(name="TeleOp", group="TeleOp")
public class Tank extends OpMode {
    private HardwareMap hardwareMap;
    TelemetryData tData = new TelemetryData(telemetry);  // "Drive" is just a label

    Drive drive = new Drive();
    @Override
    public void init() {
        drive.init(hardwareMap);
    }

    @Override
    public void loop() {
        drive.run();
        tData.addData("Values" , drive.getLeftStick() + drive.getRightStick());
        tData.update();
    }
}
