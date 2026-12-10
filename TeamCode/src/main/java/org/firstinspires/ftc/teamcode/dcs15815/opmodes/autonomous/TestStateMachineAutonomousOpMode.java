package org.firstinspires.ftc.teamcode.dcs15815.opmodes.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotConfiguration;
import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotShootState;
import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotStateMachineAutonomousOpMode;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderBot.DefenderBotPosition;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderUtilities.DefenderAlliance;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine.DriveToPositionState;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine.DriveToSuperPositionState;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine.RunOnceState;

@Disabled
@Autonomous(name = "UP Test: Shoot + Park", group = "TEST")
public class TestStateMachineAutonomousOpMode extends BuzzBotStateMachineAutonomousOpMode {

    @Override
    public void setup() {

        startingSide = StartingSide.UP;
        DefenderAlliance.getInstance().setColor(DefenderAlliance.Color.RED);

        stateMachine
                .setDebugging(true)
                .setBot(bot)
                .setOpMode(this)

// This is the cleanest way to set a starting position
//                .setStartingSuperPosition("UP_START")

// Here's how to use a SetCurrentPositionState
            .startWithState(
//                SetCurrentPositionState
//                    .where(new DefenderBotPosition(95, -18, 0))
//                    .setLabel("START")

// Here's how to use a RunOnceState to set current position
                RunOnceState
                    .make(() -> {
                        bot.navigation.setPosition(DefenderBotPosition.where(70, -13, 0));
                    })
                    .setLabel("START")
            ).andThen(
//                .startWithState(
                        BuzzBotShootState
                                .make()
                                .setLabel("SHOOT THE PRELOADS")
//            ).andThen(
//                DriveToPositionState
//                    .where(new DefenderBotPosition(64, -42, 0), 0)
//                    .setLabel("LEAVE THE WALL")
                ).andThen(
                    DriveToPositionState
                        .where(DefenderBotPosition.where(50, -49, 0), 0)
                        .setLabel("SIDEWAYS")

                ).andThen(
                        DriveToPositionState
                                .where(DefenderBotPosition.where(-18, -56, 0), 0)
                                .setLabel("PARK")
//                    DriveToSuperPositionState
//                        .where("UP_PARK", 0)
//                        .setLabel("PARK")

                );
    }
}