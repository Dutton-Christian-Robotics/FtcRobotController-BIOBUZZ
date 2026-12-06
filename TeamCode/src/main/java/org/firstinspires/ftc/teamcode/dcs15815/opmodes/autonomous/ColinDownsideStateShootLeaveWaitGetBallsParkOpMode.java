package org.firstinspires.ftc.teamcode.dcs15815.opmodes.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotShootState;
import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotStateMachineAutonomousOpMode;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderBot.DefenderBotPosition;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine.DriveToPositionState;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine.RunOnceState;

// This opmode was disabled on 2026-12-04 because it had not yet been fully tested
// and was not ready for the West Michigan League Tournament on 2026-12-05.
// Work on this should resume after the competition.
// Also, the name of this opmode should be renamed as it does not match
// what is happening in the opmode (e.g. up vs down)

@Disabled
@Autonomous(name = "UP Test: Shoot + Park (Colin State)", group = "Up", preselectTeleOp = "Driver Controlled")
public class ColinDownsideStateShootLeaveWaitGetBallsParkOpMode extends BuzzBotStateMachineAutonomousOpMode {

    @Override
    public void setup() {

        startingSide = StartingSide.UP;

        stateMachine
//            .setDebugging(true)
                .setBot(bot)
                .setOpMode(this)
                .startWithState(
                        RunOnceState
                                .make(() -> {
                                    bot.navigation.setPosition(new DefenderBotPosition(95, -18, 0));
//                                bot.shooter.changeShooterPower(DecodeConfiguration.BLUE4_SHOOTER_MOTOR_POWER);
                                })
                                .setLabel("START")
                ).andThen(
                        BuzzBotShootState
                                .make()
                                .setLabel("SHOOT THE PRELOADS")
                ).andThen(
                        DriveToPositionState
                                .where(new DefenderBotPosition(90, -42, 0), 0)
                                .setLabel("LEAVE THE WALL")
                ).andThen(
                        DriveToPositionState
                                .where(new DefenderBotPosition(-30, -42, 0), 0)
                                .setLabel("PARK")

                );
    }
}