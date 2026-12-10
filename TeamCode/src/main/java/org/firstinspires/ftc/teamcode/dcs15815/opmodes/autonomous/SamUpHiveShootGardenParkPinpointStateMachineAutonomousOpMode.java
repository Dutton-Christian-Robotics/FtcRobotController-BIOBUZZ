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

        DefenderBotPosition p1;
        DefenderBotPosition p2;
        DefenderBotPosition p3;
        DefenderBotPosition p4;
        DefenderBotPosition p5;
        DefenderBotPosition p6;

        if (DefenderAlliance.getInstance().isRed()) {
            p1 = new DefenderBotPosition(61, -15.5, 0);
            //start position
            p2 = new DefenderBotPosition(54, -12, 0);
            //move away from wall
            p3 = new DefenderBotPosition(54, -12, -90);
            //turn
            p4 = new DefenderBotPosition(63.5, -63, -90);
            //garden
            p5 = new DefenderBotPosition(60, -51.5, 180);
            //prepare to park
            p6 = new DefenderBotPosition(-24, -51.5, 180);
            //park
        } else if (DefenderAlliance.getInstance().isBlue()) {
            p1 = new DefenderBotPosition(-61, 15.5, 180);
            //start position
            p2 = new DefenderBotPosition(-54, 12, 180);
            //move away from wall
            p3 = new DefenderBotPosition(-54, 12, 90);
            //turn
            p4 = new DefenderBotPosition(-63.5, 63, 90);
            //garden
            p5 = new DefenderBotPosition(-60, 51.5, 0);
            //prepare to park
            p6 = new DefenderBotPosition(24, 51.5, 0);
            //park
        } else {
            p1 = new DefenderBotPosition(0, 0, 0);
            p2 = new DefenderBotPosition(0, 0, 0);
            p3 = new DefenderBotPosition(0, 0, 0);
            p4 = new DefenderBotPosition(0, 0, 0);
            p5 = new DefenderBotPosition(0, 0, 0);
            p6 = new DefenderBotPosition(0, 0, 0);
        }

        stateMachine
//            .setDebugging(true)
                .setBot(bot)
                .setOpMode(this)
                .startWithState(
                    RunOnceState
                            .make(() -> {
                                DefenderBotPosition startPosition;
                                if (DefenderAlliance.getInstance().isRed()) {
                                    startPosition =  p1;
                                } else if (DefenderAlliance.getInstance().isBlue()) {
                                    startPosition = p1;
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
                                .where(p2, 0)
                                .setLabel("MOVE AWAY FROM WALL")
                ).andThen(
                        DriveToPositionState
                                .where(p3, 0)
                                .setLabel("TURN")
                ).andThen(
                        DriveToPositionState
                                .where(p4, 0)
                                .setBeforeStart(() -> {
                                    bot.intake.turnOn();
                                    sleep(350);
                                })
                                .setBeforeStop(() -> {
                                  bot.intake.turnOff();
                                })
                                .setLabel("HARVEST FROM GARDEN")
                //Maybe we want to go shoot before parking, I don't really know
                ).andThen(
                        DriveToPositionState
                                .where(p5, 0)
                                .setLabel("TURN TO GO PARK")
                ).andThen(
                        DriveToPositionState
                                .where(p6, 0)

                ).andThen(
                        RunOnceState
                           .make((() -> {
                                bot.drivetrain.stopDriving();
                           }))

                );



    }
}
