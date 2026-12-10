package org.firstinspires.ftc.teamcode.dcs15815.BuzzBot;

import com.qualcomm.hardware.rev.RevBlinkinLedDriver;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderUtilities.DefenderAlliance;



public abstract class BuzzBotAutonomousOpMode extends LinearOpMode {

    public enum StartingSide {
        UP,
        DOWN,
        UNKNOWN
    }


    public BuzzBot bot; // = new BuzzBot(hardwareMap, BuzzBotConfiguration.class, telemetry);
    public DefenderAlliance.Color allianceColor = DefenderAlliance.Color.UNKNOWN;
    public StartingSide startingSide = StartingSide.UNKNOWN;

    public void setAlliance() {
        DefenderAlliance.getInstance().setColor(allianceColor);
    }


    public void setup() {

    }

    public void finalInit() {

    }

    @Override
    public final void runOpMode() {
        bot = new BuzzBot(hardwareMap, BuzzBotConfiguration.class, telemetry);


        bot.abortOpMode = () -> isStopRequested();

        setup();

        telemetry.addData("Determining alliance...", "");
        telemetry.update();
        bot.effects.setPattern(RevBlinkinLedDriver.BlinkinPattern.LARSON_SCANNER_GRAY);

        sleep(BuzzBotConfiguration.VISION_WAIT_FOR_READY_TIME_AUTONOMOUS);
        if (startingSide == StartingSide.UP) {
            allianceColor = bot.vision.inferAllianceStartingUp();

        } else if (startingSide == StartingSide.DOWN) {
            allianceColor = bot.vision.inferAllianceStartingDown();
        }


        setAlliance();

        if (DefenderAlliance.getInstance().isRed()) {
            telemetry.addData("Alliance", "RED");
            bot.effects.heartbeatRed();

        } else if (DefenderAlliance.getInstance().isBlue()) {
            telemetry.addData("Alliance", "BLUE");
            bot.effects.heartbeatBlue();

        } else {
            telemetry.addData("Alliance", "unknown");
            bot.effects.heartbeatGray();

        }
        telemetry.update();

        finalInit();

        waitForStart();

        if (DefenderAlliance.getInstance().isRed()) {
            bot.effects.strobeRed();

        } else if (DefenderAlliance.getInstance().isBlue()) {
            bot.effects.strobeBlue();

        } else {
            telemetry.addData("Alliance", "unknown");
            bot.effects.strobeWhite();

        }

        try {
            performAutonomous();

        } catch (Exception e) {

        }


        if (DefenderAlliance.getInstance().isRed()) {
            bot.effects.breathRed();

        } else if (DefenderAlliance.getInstance().isBlue()) {
            bot.effects.breathBlue();

        } else {
            bot.effects.breathGray();
        }

        bot.shooter.moveGateToBlockPosition();

        while (opModeIsActive()) {
            // Just wait until our auton time is up.
            // If we don't have this, then the opmode ends immediately
            // and we don't see the breathing lights
        }

    }

    public abstract void performAutonomous();

}
