package org.firstinspires.ftc.teamcode.dcs15815.DefenderStateMachine;

import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBot;
import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotConfiguration;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderBot.DefenderBotPosition;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderBot.DefenderBotSuperPosition;

public class DriveToSuperPositionState extends DefenderState {
	private DefenderBotSuperPosition superTarget;
	private DefenderBotPosition target;
	private boolean stopAfterDriving = true;
	private long holdTime = 0;
	private double powerFactor = 1;
	private double powerOverride = 0;


	public DriveToSuperPositionState(DefenderBotSuperPosition p) {
		super();
		superTarget = p;
//		holdTime = 0;
//		powerFactor = 1;
//		powerOverride = 0;

	}

	public DriveToSuperPositionState(DefenderBotSuperPosition p, long t) {
		super();
		superTarget = p;
		holdTime = t;
//		powerFactor = 1;
//		powerOverride = 0;
	}

	public DriveToSuperPositionState(String configName, long t) {
		super();
		try {
			superTarget = (DefenderBotSuperPosition) BuzzBotConfiguration.class.getField(configName).get(BuzzBotConfiguration.class);
			holdTime = t;
//			powerFactor = 1;
//			powerOverride = 0;
		} catch (Exception e) {
			System.out.println("Could not find that position.");
		}
	}

	public static DriveToSuperPositionState make(DefenderBotSuperPosition p) {
		return new DriveToSuperPositionState(p);
	}

	public static DriveToSuperPositionState make(DefenderBotSuperPosition p, long t) {
		return new DriveToSuperPositionState(p, t);
	}

	public static DriveToSuperPositionState make(String configName) {
		return new DriveToSuperPositionState(configName, 0);
	}

	public static DriveToSuperPositionState make(String configName, long t) {
		return new DriveToSuperPositionState(configName, t);
	}

	public static DriveToSuperPositionState where(String configName) {
		return new DriveToSuperPositionState(configName, 0);
	}

	public static DriveToSuperPositionState where(String configName, long t) {
		return new DriveToSuperPositionState(configName, t);
	}

	public static DriveToSuperPositionState where(DefenderBotSuperPosition pos, long t) {
		return new DriveToSuperPositionState(pos, t);
	}

	public DriveToSuperPositionState setPowerFactor(double n) {
		powerFactor = n;
		return this;
	}

	public DriveToSuperPositionState setPowerOverride(double n) {
		powerOverride = n;
		return this;
	}



	@Override
	public void run() {
		BuzzBot bot = (BuzzBot) stateMachine.bot;
		if (target == null) {
			target = superTarget.collapse();
		}

		bot.navigation.updatePosition();
		if (stateMachine.isDebugging) {
			if (stateLabel != null) {
				stateMachine.opMode.telemetry.addData("Driving: ", powerFactor);
			}
			stateMachine.opMode.telemetry.addData("PF: ", powerFactor);
			stateMachine.opMode.telemetry.addData("PO: ", powerOverride);
		}

		double power;
		if (powerOverride > 0) {
			power = powerOverride;
		} else {
			power = powerFactor * BuzzBotConfiguration.DRIVETRAIN_POWER_MAX_AUTONOMOUS;
		}

		try {
			if (stateMachine.isDebugging) {
				stateMachine.opMode.telemetry.addData("Power: ", power);
				stateMachine.opMode.telemetry.update();
			}
			if (bot.navigation.driveToFromCurrent(target.asPose2D(), power, 0)) {
				if (stateMachine.isDebugging) {
					stateMachine.addTelemetryLine("Arrived at target");
				}
				isFinished = true;
				if (holdTime > 0) {
					if (stateMachine.isDebugging) {
						stateMachine.addTelemetryLine("Holding: " + holdTime);
					}
					bot.sleep(holdTime);
				}
			}

		} catch (Exception e) {
			isFinished = true;

		} finally {


		}
	}
}