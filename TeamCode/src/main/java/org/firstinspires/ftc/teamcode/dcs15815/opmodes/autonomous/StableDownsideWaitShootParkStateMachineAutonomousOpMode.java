package org.firstinspires.ftc.teamcode.dcs15815.opmodes.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotStateMachineAutonomousOpMode;
import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotWaitThenShootState;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderBot.DefenderBotMotion;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine.TimedDriveState;

// This opmode was originally named StableDownsideWaitShootParkStateMachineAutonomousOpMode
// it was renamed for ease of use in file management
// Based on code originally written by Royce Daley


@Autonomous(name = "DOWN: Wait + Shoot + Park (Stable)", group = "STABLE", preselectTeleOp = "Driver Controlled")
public class StableDownsideWaitShootParkStateMachineAutonomousOpMode extends BuzzBotStateMachineAutonomousOpMode {

    @Override
    public void setup() {

        startingSide = StartingSide.DOWN;

        stateMachine
//            .setDebugging(true)
            .setBot(bot)
            .setOpMode(this)
            .startWithState(
                BuzzBotWaitThenShootState
                    .make()
                    .setLabel("WAIT THEN SHOOT")
            ).andThen(
                TimedDriveState
                    .moving(DefenderBotMotion.make(-0.3, 0, 0), 900)
                    .setLabel("MOVE AWAY FROM THE WALL")
            ).andThen(
                TimedDriveState
                    .moving(DefenderBotMotion.make(0, -.6, 0), 1700)
//                        .moving(DefenderBotMotion.make(0, .6, 0), 1800)
                    .setLabel("STRAFE")
            );
    }
}