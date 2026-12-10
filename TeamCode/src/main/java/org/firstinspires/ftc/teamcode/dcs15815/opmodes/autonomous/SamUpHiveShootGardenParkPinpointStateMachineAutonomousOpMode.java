package org.firstinspires.ftc.teamcode.dcs15815.opmodes.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotShootState;
import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotStateMachineAutonomousOpMode;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderBot.DefenderBotPosition;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderUtilities.DefenderAlliance;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine.DriveToPositionState;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine.RunOnceState;

@Autonomous(name = "Up: Shoot + Garden + Park (Sam)", group = "Up", preselectTeleOp = "Driver Controlled")
public class SamUpHiveShootGardenParkPinpointStateMachineAutonomousOpMode extends BuzzBotStateMachineAutonomousOpMode {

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
                                DefenderBotPosition startPosition;
                                if (DefenderAlliance.getInstance().isRed()) {
                                    startPosition =  new DefenderBotPosition(69, -12, 0);
                                } else if (DefenderAlliance.getInstance().isBlue()) {
                                    startPosition =  new DefenderBotPosition(-69, 12, 180); // blue position
                                } else {
                                    // Really really hope this is never true
                                    startPosition =  new DefenderBotPosition(0, 0, 0);
                                }

                                bot.navigation.setPosition(startPosition);
//                                bot.shooter.changeShooterPower(DecodeConfiguration.BLUE4_SHOOTER_MOTOR_POWER);
                            })
                            .setLabel("START")
                ).andThen(
                        BuzzBotShootState
                                .make()
                                .setLabel("SHOOT THE PRELOADS")
                ).andThen(
                        DriveToPositionState
                                .where(new DefenderBotPosition(60, -12, 0), 0)
                                .setLabel("MOVE AWAY FROM WALL")
//                ).andThen(
//                        DriveToPositionState
//                                .where(new DefenderBotPosition(60, -12, -90), 0)
//                                .setLabel("TURN")
//                ).andThen(
//                        DriveToPositionState
//                                .where(new DefenderBotPosition(68.5, -12, -90), 0)
//                                .setLabel("STRAFE BACK TO WALL")
                ).andThen(
                        DriveToPositionState
                                .where(new DefenderBotPosition(78.5, -55, -90), 0)
                                .setPowerOverride(.2)
                                .setBeforeStart(() -> {
                                    bot.intake.turnOn();
                                    sleep(800);
                                })
//                                .setBeforeStop(() -> {
//                                     sleep(1500);
//                                  bot.intake.turnOff();
//                                })
                                .setLabel("HARVEST FROM GARDEN")
                //Maybe we want to go shoot before parking, I don't really know
                ).andThen(
                        DriveToPositionState
                                .where(new DefenderBotPosition(60, -51.5, 180), 0)
                                .setLabel("TURN TO GO PARK")
                ).andThen(
                        DriveToPositionState
                                .where(new DefenderBotPosition(-24, -51.5, 180), 0)

                ).andThen(
                        RunOnceState
                           .make((() -> {
                                bot.drivetrain.stopDriving();
                           }))

                );



    }
}
