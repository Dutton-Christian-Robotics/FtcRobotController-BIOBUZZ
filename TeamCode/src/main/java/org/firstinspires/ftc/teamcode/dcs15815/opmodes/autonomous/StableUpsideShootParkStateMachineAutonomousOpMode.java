package org.firstinspires.ftc.teamcode.dcs15815.opmodes.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotShootState;
import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotStateMachineAutonomousOpMode;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderBot.DefenderBotMotion;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine.TimedDriveState;

// This opmode was originally named StableUpsideShootParkStateMachineAutonomousOpMode
// it was renamed for ease of use in file management
// Based on code originally written by Sam Klynstra

@Autonomous(name = "UP: Shoot + Park (Stable)", group = "STABLE", preselectTeleOp = "Driver Controlled")
public class StableUpsideShootParkStateMachineAutonomousOpMode extends BuzzBotStateMachineAutonomousOpMode {

    @Override
    public void setup() {

        startingSide = StartingSide.UP;

        stateMachine
//            .setDebugging(true)
            .setBot(bot)
            .setOpMode(this)
            .startWithState(
                BuzzBotShootState
                    .make()
                    .setLabel("SHOOT THE PRELOADS")
            ).andThen(
                TimedDriveState
                    .moving(DefenderBotMotion.make(-0.4, 0, 0), 750)
                    .setLabel("MOVE AWAY FROM THE WALL")
            ).andThen(
                TimedDriveState
                    .moving(DefenderBotMotion.make(0, -0.6, 0), 1300)
                    .setLabel("STRAFE")
            ).andThen(
                TimedDriveState
                    .moving(DefenderBotMotion.make(-0.4, 0, 0), 2500)
//                    .moving(DefenderBotMotion.make(0, -.6, 0), 1300)
                    .setLabel("STRAFE")
            ).andThen(
                TimedDriveState
                    .moving(DefenderBotMotion.make(-0.40, 0, 0), 2450)
                    .setLabel("GO PARK")
            ).andThen(
                TimedDriveState
//                    .moving(DefenderBotMotion.make(0, 0.2, 0), 500)
                    .moving(DefenderBotMotion.make(0, -0.2, 0), 1100)
                    .setLabel("SAFETY STRAFE")
            );
    }
}