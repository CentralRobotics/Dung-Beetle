package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {

    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("rightfront");
        c.frontRightName.set("leftfront");
        c.backLeftName.set("rightback");
        c.backRightName.set("leftback");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(1.1658978649950404);
        c.yPodOffset.set(0.3074175917257474);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.2689246473588251);
                Controller secondaryTranslationalForward = Controller.proportional(0.09936047140016568);
                Controller primaryTranslationalLateral = Controller.proportional(0.3274204082575876);
                Controller secondaryTranslationalLateral = Controller.proportional(0.12097309201674038);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.01729290172563491));
                c.brake.set(Controller.proportionalFeedforward(0.014698966466789672));

                c.headingFeedback.set(Controller.proportional(3.6215698414606154));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.04130351661029125, 0.006965292048400476));

                c.linearBrakeCoefficients.set(Matrix.diag(0.07503750084880767, 0.044122653547561924));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.001596844697105113, 0.0026439075891137305));

                c.maxAchievableForwardVelocity.set(56.02070083435293);
                c.maxAchievableStrafeVelocity.set(48.260902487534395);
                c.naturalForwardDeceleration.set(35.694232234899296);
                c.naturalStrafeDeceleration.set(50.01460376007049);
            }
    );
}