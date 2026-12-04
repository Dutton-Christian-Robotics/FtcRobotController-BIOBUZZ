package org.firstinspires.ftc.teamcode.dcs15815.opmodes.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotShootState;
import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotStateMachineAutonomousOpMode;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderBot.DefenderBotPosition;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine.DriveToPositionState;

@Autonomous(name = "UP Test: Shoot + Park", group = "TEST", preselectTeleOp = "Driver Controlled")
public class TestStateMachineAutonomousOpMode extends BuzzBotStateMachineAutonomousOpMode {

    @Override
    public void setup() {

        startingSide = StartingSide.UP;

        stateMachine
            .setDebugging(true)
            .setBot(bot)
            .setOpMode(this)

// This is the cleanest way to set a starting position
            .setStartingPosition(new DefenderBotPosition(70, -16, 0))

// Here's how to use a SetCurrentPositionState
//            .startWithState(
//                SetCurrentPositionState
//                    .where(new DefenderBotPosition(95, -18, 0))
//                    .setLabel("START")

// Here's how to use a RunOnceState to set current position
//                RunOnceState
//                    .make(() -> {
//                        bot.navigation.setPosition(new DefenderBotPosition(95, -18, 0));
//                    })
//                    .setLabel("START")
//            ).andThen(
            .startWithState(
                BuzzBotShootState
                    .make()
                    .setLabel("SHOOT THE PRELOADS")
            ).andThen(
                DriveToPositionState
                    .where(new DefenderBotPosition(64, -42, 0), 0)
                    .setLabel("LEAVE THE WALL")
            ).andThen(
                DriveToPositionState
                    .where(new DefenderBotPosition(-18, -60, 0), 0)
                    .setLabel("PARK")

            );
    }
}