package org.firstinspires.ftc.teamcode.dcs15815.opmodes.unused;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBot;
import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotAutonomousOpMode;
import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotShootState;
import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotStateMachineAutonomousOpMode;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderBot.DefenderBotPosition;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine.DriveToPositionState;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine.RunOnceState;

@Disabled
@Autonomous(name = "Sam's Why Are There So Many Autons", group = "Samples")
public class SamWhyAreThereSoManyAutonsOpMode extends BuzzBotStateMachineAutonomousOpMode {

    BuzzBot bot;

    @Override
    public void setup() {

        stateMachine
                .setOpMode(this)
                .setDebugging(true)
                .startWithState(
                        RunOnceState
                                .make(() -> {
                                    bot.navigation.setPosition(69, -12, 0);
                                })
                                .setLabel("START")
                ).andThen(
                        BuzzBotShootState
                                .make()
                                .setLabel("SHOOT PRELOAD")
                ).andThen(
                        DriveToPositionState
                                .where(new DefenderBotPosition(-32, -69, -90), 0)
                                .setLabel("RED LOADING ZONE PARK")
                );



    }
}