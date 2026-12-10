/*
This sample FTC OpMode uses methods of the Datalogger class to specify and
collect robot data to be logged in a CSV file, ready for download and charting.

For instructions, see the tutorial at the FTC Wiki:
https://github.com/FIRST-Tech-Challenge/FtcRobotController/wiki/Datalogging


The Datalogger class is suitable for FTC OnBot Java (OBJ) programmers.
Its methods can be made available for FTC Blocks, by creating myBlocks in OBJ.

Android Studio programmers can see instructions in the Datalogger class notes.

Credit to @Windwoes (https://github.com/Windwoes).

*/


package org.firstinspires.ftc.teamcode.dcs15815.opmodes.utility;


import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.Utility;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBot;
import org.firstinspires.ftc.teamcode.dcs15815.BuzzBot.BuzzBotConfiguration;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderUtilities.Datalogger;

@Disabled
@Utility(name = "Shooter Datalogging", description = "Datalogging")
public class ShooterDatalogger extends LinearOpMode
{
	Datalog datalog;
	VoltageSensor battery;
	BuzzBot bot;
	public static final String TIMES_STARTED_KEY = "Times started";
	private ElapsedTime runtime = new ElapsedTime();

	@Override
	public void runOpMode() throws InterruptedException
	{
		// Get devices from the hardwareMap.
		// If needed, change "Control Hub" to (e.g.) "Expansion Hub 1".
		battery = hardwareMap.voltageSensor.get("Control Hub");
		bot = new BuzzBot(hardwareMap, BuzzBotConfiguration.class, telemetry);

		int timesStarted = (int) blackboard.getOrDefault(TIMES_STARTED_KEY, 0);
		blackboard.put(TIMES_STARTED_KEY, timesStarted + 1);
		int fileNumber = timesStarted +1;


		String motorMode="Without encoders";

		// You do not need to fill every field of the datalog
		// every time you call writeLine(); those fields will simply
		// contain the last value.
		//shooter.shooterRight.setVelocityPIDFCoefficients(1.26,0.126,0,12.6);
		//shooter.shooterLeft.setVelocityPIDFCoefficients(1.26,0.126,0,12.6);
		bot.shooter.motorLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
		bot.shooter.motorRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

		telemetry.setMsTransmissionInterval(50);
		PIDFCoefficients pidfOrig =  bot.shooter.motorLeft.getPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER);
		// motorMode="Not using encoders";
		bot.shooter.moveGateToBlockPosition();
		bot.shooter.stopAgitatorCycle();
		while(!isStarted()) {
			if(gamepad1.b)
			{
				bot.shooter.motorLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
				bot.shooter.motorRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
				motorMode="PID newP:5 I:1, d:0,F:12.6";
				bot.shooter.motorLeft.setVelocityPIDFCoefficients(5,1,0,12.6);
				bot.shooter.motorRight.setVelocityPIDFCoefficients(5,1,0,12.6);
				pidfOrig =  bot.shooter.motorLeft.getPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER);
			}
			if(gamepad1.a)
			{
				//shooter.shooterLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
				//shooter.shooterRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
				motorMode="Using encoders";
				bot.shooter.motorRight.setVelocityPIDFCoefficients(10,1.0,0,12.6);
				bot.shooter.motorLeft.setVelocityPIDFCoefficients(10,1.0,0,12.6);
				pidfOrig =  bot.shooter.motorLeft.getPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER);
			}
			if(gamepad1.y)
			{
				bot.shooter.motorLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
				bot.shooter.motorRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
				motorMode="Run using encoders";
				pidfOrig =  bot.shooter.motorLeft.getPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER);
			}
			if(gamepad1.x)
			{
				motorMode="Error, pick different button";
			}
			if (gamepad1.right_bumper)
			{
				bot.shooter.currentShooterPower = bot.shooter.currentShooterPower +.0001;
				if(bot.shooter.currentShooterPower > 1) bot.shooter.currentShooterPower=1;
			}
			if (gamepad1.left_bumper)
			{
				bot.shooter.currentShooterPower = bot.shooter.currentShooterPower -.0001;
				if(bot.shooter.currentShooterPower < 0) bot.shooter.currentShooterPower=0;
			}
			telemetry.addLine("FileName datalog_0" + fileNumber);
			telemetry.addData("Shooter Power ", bot.shooter.currentShooterPower);
			telemetry.addData("P,I,D,F (orig)", "%.04f, %.04f, %.04f, %.04f",
				   pidfOrig.p, pidfOrig.i, pidfOrig.d, pidfOrig.f);
			telemetry.addLine(motorMode);
			telemetry.update();
			sleep(5);

		}
		// Initialize the datalog
		if(fileNumber <10)
		{
			datalog = new Datalog("datalog_0"+ fileNumber);
		}
		else {
			datalog = new Datalog("datalog_"+ fileNumber);
		}
		datalog.battery.set(battery.getVoltage());
		datalog.writeLine();

		waitForStart();
		runtime.reset();

		bot.shooter.turnOn();
		boolean shootEnabled=false;
		for (int i = 0; opModeIsActive(); i++)
		{
			// Note that the order in which we set datalog fields
			// does *not* matter! The order is configured inside
			// the Datalog class constructor.
			if(runtime.milliseconds() > 1000 && !shootEnabled)
			{
				bot.shooter.turnOnLift();
				bot.shooter.moveGateToShootPosition();
				bot.shooter.startAgitatorCycle();
				shootEnabled=true;
			}

			datalog.battery.set(battery.getVoltage());

			datalog.leftShooter.set(bot.shooter.motorLeft.getVelocity());
			datalog.rightShooter.set(bot.shooter.motorRight.getVelocity());
			datalog.intake.set(bot.shooter.motorLift.getVelocity());
			datalog.leftShooterpwr.set(bot.shooter.motorLeft.getPower());
			datalog.rightShooterpwr.set(bot.shooter.motorRight.getPower());
			datalog.intakepwr.set(bot.shooter.motorLift.getPower());
			datalog.leftCurrent.set(bot.shooter.motorLeft.getCurrent(CurrentUnit.AMPS));
			datalog.rightCurrent.set(bot.shooter.motorRight.getCurrent(CurrentUnit.AMPS));
			datalog.intakeCurrent.set(bot.shooter.motorLift.getCurrent(CurrentUnit.AMPS));



			// The logged timestamp is taken when writeLine() is called.
			datalog.writeLine();

			// Datalog fields are stored as text only; do not format here.
			telemetry.addLine();
			telemetry.addData("Battery", datalog.battery);

			telemetry.update();

			//sleep(20);
		}



		/*
		 * The datalog is automatically closed and flushed to disk after
		 * the OpMode ends - no need to do that manually :')
		 */
	}

	/*
	 * This class encapsulates all the fields that will go into the datalog.
	 */
	public static class Datalog
	{
		// The underlying datalogger object - it cares only about an array of loggable fields
		private final Datalogger datalogger;

		// These are all of the fields that we want in the datalog.
		// Note that order here is NOT important. The order is important in the setFields() call below
		public Datalogger.GenericField leftShooter        = new Datalogger.GenericField("Left Velocity");
		public Datalogger.GenericField rightShooter         = new Datalogger.GenericField("Right Velocity");
		public Datalogger.GenericField intake         = new Datalogger.GenericField("Intake Velocity");
		public Datalogger.GenericField leftShooterpwr        = new Datalogger.GenericField("Left Power");
		public Datalogger.GenericField rightShooterpwr         = new Datalogger.GenericField("Right Power");
		public Datalogger.GenericField intakepwr         = new Datalogger.GenericField("Intake Power");
		public Datalogger.GenericField leftCurrent        = new Datalogger.GenericField("Left Current");
		public Datalogger.GenericField rightCurrent         = new Datalogger.GenericField("Right Current");
		public Datalogger.GenericField intakeCurrent         = new Datalogger.GenericField("Intake Current");
		public Datalogger.GenericField battery      = new Datalogger.GenericField("Battery");

		public Datalog(String name)
		{
			// Build the underlying datalog object
			datalogger = new Datalogger.Builder()

				   // Pass through the filename
				   .setFilename(name)

				   // Request an automatic timestamp field
				   .setAutoTimestamp(Datalogger.AutoTimestamp.DECIMAL_SECONDS)

				   // Tell it about the fields we care to log.
				   // Note that order *IS* important here! The order in which we list
				   // the fields is the order in which they will appear in the log.
				   .setFields(
						 leftShooter,
						 rightShooter,
						 intake,
						 leftShooterpwr,
						 rightShooterpwr,
						 intakepwr,
						 leftCurrent,
						 rightCurrent,
						 intakeCurrent,
						 battery
				   )
				   .build();
		}

		// Tell the datalogger to gather the values of the fields
		// and write a new line in the log.
		public void writeLine()
		{
			datalogger.writeLine();
		}
	}
}