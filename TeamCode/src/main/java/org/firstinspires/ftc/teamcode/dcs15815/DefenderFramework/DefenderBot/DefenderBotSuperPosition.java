package org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderBot;

import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderUtilities.DefenderAlliance;

public class DefenderBotSuperPosition {
	private DefenderBotPosition redPosition;
	private DefenderBotPosition bluePosition;
	private DefenderBotPosition fallbackPosition;

	public DefenderBotSuperPosition() {
	}
	public DefenderBotSuperPosition(DefenderBotPosition r, DefenderBotPosition b, DefenderBotPosition f) {
		redPosition = r;
		bluePosition = b;
		fallbackPosition = f;
	}

	public static DefenderBotSuperPosition whereRedPositionIs(DefenderBotPosition r) {
		DefenderBotSuperPosition sp = new DefenderBotSuperPosition();
		sp.redPosition = r;
		return sp;
	}

	public static DefenderBotSuperPosition whereBluePositionIs(DefenderBotPosition b) {
		DefenderBotSuperPosition sp = new DefenderBotSuperPosition();
		sp.bluePosition = b;
		return sp;
	}

	public static DefenderBotSuperPosition whereFallbackPositionIs(DefenderBotPosition f) {
		DefenderBotSuperPosition sp = new DefenderBotSuperPosition();
		sp.fallbackPosition = f;
		return sp;
	}

	public DefenderBotSuperPosition andRedPositionIs(DefenderBotPosition r) {
		redPosition = r;
		return this;
	}

	public DefenderBotSuperPosition andBluePositionIs(DefenderBotPosition b) {
		bluePosition = b;
		return this;
	}

	public DefenderBotSuperPosition andFallbackPositionIs(DefenderBotPosition f) {
		fallbackPosition = f;
		return this;
	}

	public DefenderBotPosition redPosition() {
		return redPosition;
	}

	public DefenderBotPosition bluePosition() {
		return bluePosition;
	}

	public DefenderBotPosition fallbackPosition() {
		return fallbackPosition;
	}

	public DefenderBotPosition collapse() {
		if (DefenderAlliance.getInstance().isRed()) {
			return redPosition;
		} else if (DefenderAlliance.getInstance().isBlue()) {
			return bluePosition;
		} else {
			return fallbackPosition;
		}
	}

	public DefenderBotPosition settle() {
		return collapse();
	}

	public DefenderBotPosition resolve() {
		return collapse();
	}

	public DefenderBotPosition correctPosition() {
		return collapse();
	}



}
