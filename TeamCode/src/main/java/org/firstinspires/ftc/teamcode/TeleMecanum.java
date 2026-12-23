package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.Rev9AxisImuOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import org.firstinspires.ftc.robotcore.external.JavaUtil;

@TeleOp(name = "Tele-Mecanum")
public class TeleMecanum extends LinearOpMode {

    private DcMotor leftfront;
    private DcMotor leftback;
    private IMU _9IMU;
    private VoltageSensor ControlHub_VoltageSensor;
    private DcMotor intake;
    private DcMotor transfer;
    private DcMotor shooter;
    private DcMotor rightback;
    private DcMotor rightfront;

    /**
     * This sample contains the bare minimum Blocks for any regular OpMode. The 3 blue
     * Comment Blocks show where to place Initialization code (runs once, after touching the
     * DS INIT button, and before touching the DS Start arrow), Run code (runs once, after
     * touching Start), and Loop code (runs repeatedly while the OpMode is active, namely not
     * Stopped).
     */
    @Override
    public void runOpMode() {
        double Voltage;
        float y;
        double x;
        float rx;
        double trigs;
        int intake_transfer;
        double Denominator;

        leftfront = hardwareMap.get(DcMotor.class, "leftfront");
        leftback = hardwareMap.get(DcMotor.class, "leftback");
        _9IMU = hardwareMap.get(IMU.class, "9IMU");
        ControlHub_VoltageSensor = hardwareMap.get(VoltageSensor.class, "Control Hub");
        intake = hardwareMap.get(DcMotor.class, "intake");
        transfer = hardwareMap.get(DcMotor.class, "transfer");
        shooter = hardwareMap.get(DcMotor.class, "shooter");
        rightback = hardwareMap.get(DcMotor.class, "rightback");
        rightfront = hardwareMap.get(DcMotor.class, "rightfront");

        // Put initialization blocks here.
        leftfront.setDirection(DcMotor.Direction.REVERSE);
        leftback.setDirection(DcMotor.Direction.REVERSE);
        // Create a Rev9AxisImuOrientationOnRobot object for use with a REV 9-Axis IMU,
        // specifying the IMU's orientation on the robot via the direction that the REV logo
        // on the IMU is facing and the direction that the I2C port on the IMU is facing.
        _9IMU.initialize(new IMU.Parameters(new Rev9AxisImuOrientationOnRobot(Rev9AxisImuOrientationOnRobot.LogoFacingDirection.RIGHT, Rev9AxisImuOrientationOnRobot.I2cPortFacingDirection.BACKWARD)));
        gamepad1.setLedColor(1, 0, 0, 1000);
        sleep(500);
        gamepad1.setLedColor(0, 0, 1, 1000);
        sleep(500);
        gamepad1.setLedColor(0, 1, 0, 1000);
        gamepad1.rumble(1000);
        waitForStart();
        while (opModeIsActive()) {
            // Put loop blocks here.
            Voltage = ControlHub_VoltageSensor.getVoltage();
            y = -(gamepad1.left_stick_x * -1);
            x = gamepad1.left_stick_y * 1.1;
            rx = -1 * gamepad1.right_stick_x;
            if (gamepad1.right_trigger_pressed) {
                trigs = 0.95;
            } else if (gamepad1.left_trigger_pressed) {
                trigs = 0.85;
            } else {
                trigs = 0;
            }
            if (gamepad1.cross) {
                intake_transfer = 1;
            } else if (gamepad1.triangle) {
                intake_transfer = -1;
            } else {
                intake_transfer = 0;
            }
            intake.setPower(intake_transfer);
            transfer.setPower(0.5 * intake_transfer);
            shooter.setPower(trigs);
            Denominator = JavaUtil.maxOfList(JavaUtil.createListWith(JavaUtil.sumOfList(JavaUtil.createListWith(Math.abs(x), Math.abs(y), Math.abs(rx))), 1));
            rightback.setPower(((y - x) + rx) / Denominator);
            rightfront.setPower((y + x + rx) / Denominator);
            leftfront.setPower(((y - x) - rx) / Denominator);
            leftback.setPower(((y + x) - rx) / Denominator);
            // Create a Rev9AxisImuOrientationOnRobot object for use with a REV 9-Axis IMU, specifying
            // the IMU's arbitrary orientation on the robot via an Orientation block that describes the
            // rotation that would need to be applied in order to rotate the IMU from having its logo
            // facing up and the I2C port facing forward, to its actual orientation on the robot.
            telemetry.addData("9IMU-POS", new Rev9AxisImuOrientationOnRobot(Rev9AxisImuOrientationOnRobot.xyzOrientation(90, 0, -45)));
            telemetry.addData("Voltage", ControlHub_VoltageSensor.getVoltage());
            telemetry.update();
        }
    }
}