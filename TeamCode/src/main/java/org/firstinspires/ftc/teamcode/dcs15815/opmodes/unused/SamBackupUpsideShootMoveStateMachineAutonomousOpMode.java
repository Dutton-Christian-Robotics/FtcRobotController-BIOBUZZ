package org.firstinspires.ftc.teamcode.dcs15815.opmodes.unused;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotShootState;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderBot.DefenderBotMotion;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine.TimedDriveState;
import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotStateMachineAutonomousOpMode;

// This opmode became unnecessary when we became able to park. It was
// decided that there weren't any real situations where we'd want to just
// move instead of park.

@Disabled
@Autonomous(name = "UP: Shoot + Move", group = "Up", preselectTeleOp = "Driver Controlled")
public class SamBackupUpsideShootMoveStateMachineAutonomousOpMode extends BuzzBotStateMachineAutonomousOpMode {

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
                    .moving(DefenderBotMotion.make(-0.4, 0, 0), 500)
                    .setLabel("MOVE AWAY FROM THE WALL")
            );
    }

}