package org.firstinspires.ftc.teamcode.dcs15815.opmodes.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotShootState;
import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotStateMachineAutonomousOpMode;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderBot.DefenderBotPosition;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine.DriveToPositionState;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine.RunOnceState;

@Disabled
@Autonomous(name = "UP Test: Shoot Park Colin", group = "Up", preselectTeleOp = "Driver Controlled")
public class ColinUpsideStateShootLeaveWaitGetBallsParkOpMode extends BuzzBotStateMachineAutonomousOpMode {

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
                               bot.navigation.setPosition(new DefenderBotPosition(72, -18, 0));
//                                bot.shooter.changeShooterPower(DecodeConfiguration.BLUE4_SHOOTER_MOTOR_POWER);
                           })
                           .setLabel("START")
                ).andThen(
                   BuzzBotShootState
                           .make()
                           .setLabel("SHOOT THE PRELOADS")
                ).andThen(
                   DriveToPositionState
                           .where(new DefenderBotPosition(70, -42, 0), 0)
                           .setLabel("STRAFE SIDEWAYS")

                ).andThen(
                   DriveToPositionState
                      .where(new DefenderBotPosition(-25, -47, 0), 0)
                      .setBeforeStop(() -> {
                           bot.drivetrain.stopDriving();
                      })
                      .setLabel("go to park")

                );


    }
}