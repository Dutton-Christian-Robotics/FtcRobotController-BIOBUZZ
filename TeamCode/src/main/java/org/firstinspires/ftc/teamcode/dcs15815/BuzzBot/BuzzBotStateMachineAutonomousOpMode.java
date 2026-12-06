package org.firstinspires.ftc.teamcode.dcs15815.BuzzBot;

import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderUtilities.DefenderAlliance;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine.DefenderState;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine.DefenderStateMachine;

public abstract class BuzzBotStateMachineAutonomousOpMode extends BuzzBotAutonomousOpMode {

	DefenderAlliance.Color allianceColor = DefenderAlliance.Color.UNKNOWN;

	public DefenderStateMachine stateMachine = new DefenderStateMachine();

	@Override
	public abstract void setup();

	@Override
	public final void finalInit() {
		if (!stateMachine.isDoneWithInit) {
			// All states to run during init should be single-run = no loops; we're not built to loop through them here
			for (DefenderState s : stateMachine.initStates) {
				s.setIsStarted(true);
				s.run();
			}
			stateMachine.isDoneWithInit = true;
		}
	}

	@Override
	public final void performAutonomous() {
		while (opModeIsActive() && !stateMachine.isFinished()) {
			stateMachine.run();
		}
		telemetry.addLine("All done!");
		telemetry.update();

	}


}
