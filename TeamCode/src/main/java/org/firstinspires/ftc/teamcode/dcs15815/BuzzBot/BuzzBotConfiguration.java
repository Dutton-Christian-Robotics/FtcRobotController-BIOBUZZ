package org.firstinspires.ftc.teamcode.dcs15815.BuzzBot;

//import com.acmerobotics.roadrunner.geometry.Pose2d;

import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderBot.DefenderBotPosition;
import org.firstinspires.ftc.teamcode.dcs15815.DefenderFramework.DefenderBot.DefenderBotSuperPosition;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;

//import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;

public class BuzzBotConfiguration {

	public static String colin_punction = "octothorpe";


	/* DRIVETRAIN -------------------------------------------------- */

	public static String DRIVETRAIN_MOTOR_BACK_LEFT_NAME = "drivetrain_motor_back_left";
	public static String DRIVETRAIN_MOTOR_FRONT_LEFT_NAME = "drivetrain_motor_front_left";
	public static String DRIVETRAIN_MOTOR_FRONT_RIGHT_NAME = "drivetrain_motor_front_right";
	public static String DRIVETRAIN_MOTOR_BACK_RIGHT_NAME = "drivetrain_motor_back_right";

	public static DcMotorSimple.Direction DRIVETRAIN_MOTOR_BACK_LEFT_DIRECTION = DcMotorSimple.Direction.FORWARD;
	public static DcMotorSimple.Direction DRIVETRAIN_MOTOR_FRONT_LEFT_DIRECTION = DcMotorSimple.Direction.FORWARD;
	public static DcMotorSimple.Direction DRIVETRAIN_MOTOR_FRONT_RIGHT_DIRECTION = DcMotorSimple.Direction.REVERSE;
	public static DcMotorSimple.Direction DRIVETRAIN_MOTOR_BACK_RIGHT_DIRECTION = DcMotorSimple.Direction.REVERSE;

	public static double DRIVETRAIN_POWER_MAX = 1;
	public static int DRIVETRAIN_MAX_TICKS_PER_SECOND = 2800;

	/* PID Coefficients -   -   -   -   -   -   -   -   -   -   -   -   -   -   -   -   -   -   -   - */

	public static double DRIVETRAIN_AUTON_XPID_KP = 0.008;
	public static double DRIVETRAIN_AUTON_XPID_KD = 0.00001;
	public static double DRIVETRAIN_AUTON_XPID_ACCEL = 10;

	public static double DRIVETRAIN_AUTON_YPID_KP = 0.008;
	public static double DRIVETRAIN_AUTON_YPID_KD = 0.00001;
	public static double DRIVETRAIN_AUTON_YPID_ACCEL = 10;

	public static double DRIVETRAIN_AUTON_HPID_KP = 5;
	public static double DRIVETRAIN_AUTON_HPID_KD = 0;
	public static double DRIVETRAIN_AUTON_HPID_ACCEL = 20;

	/* INTAKE ---------------------------------------------------------- */

	public static String INTAKE_MOTOR_NAME = "intake_motor";
	public static DcMotorSimple.Direction INTAKE_MOTOR_DIRECTION = DcMotorSimple.Direction.FORWARD;
	public static double INTAKE_MOTOR_POWER_MAX = 1;
	public static double INTAKE_MOTOR_POWER_FLOWER = 0.5;

	/* PROBOSCIS ---------------------------------------------------------- */

	public static double PROBOSCIS_SERVO_POWER_MAX = 1;
	public static String PROBOSCIS_SERVO_LEFT_NAME = "proboscis_servo_left";
	public static String PROBOSCIS_SERVO_RIGHT_NAME = "proboscis_servo_right";
	public static double PROBOSCIS_SERVO_LEFT_DIRECTION = -1;
	public static double PROBOSCIS_SERVO_RIGHT_DIRECTION = 1;


	/* SHOOTER ---------------------------------------------------------- */


	public static String SHOOTER_MOTOR_LEFT_NAME = "shooter_motor_left";
	public static String SHOOTER_MOTOR_RIGHT_NAME = "shooter_motor_right";
	public static String SHOOTER_MOTOR_LIFT_NAME = "shooter_lift_motor";
	public static DcMotorSimple.Direction SHOOTER_MOTOR_LEFT_DIRECTION = DcMotorSimple.Direction.REVERSE;
	public static DcMotorSimple.Direction SHOOTER_MOTOR_RIGHT_DIRECTION = DcMotorSimple.Direction.FORWARD;

	public static DcMotorSimple.Direction SHOOTER_MOTOR_LIFT_DIRECTION = DcMotorSimple.Direction.REVERSE;

	//		public static double SHOOTER_MOTOR_POWER_START = 0.95;
	public static double SHOOTER_MOTOR_POWER_START = .89;
	public static double SHOOTER_MOTOR_POWER_POLLEN = 0.9;
	public static double SHOOTER_MOTOR_POWER_NECTAR = 1;


	public static double SHOOTER_MOTOR_VELOCITY_MAX = 2400;
	public static double SHOOTER_MOTOR_POWER_MAX = 1;



	public static double SHOOTER_MOTOR_LIFT_POWER_MAX = 0.25;
	public static long SHOOTER_TIME_AFTER_MOTOR_START = 250;

	public static String SHOOTER_GATE_SERVO_LEFT_NAME = "gate_servo_left";
	public static String SHOOTER_GATE_SERVO_RIGHT_NAME = "gate_servo_right";

	public static double SHOOTER_GATE_SERVO_LEFT_POSITION_BLOCK = 0.475;
	public static double SHOOTER_GATE_SERVO_LEFT_POSITION_SHOOT = 0.65;
	public static double SHOOTER_GATE_SERVO_LEFT_POSITION_OUTTAKE = 0;

	public static double SHOOTER_GATE_SERVO_RIGHT_POSITION_SHOOT = 0.35;
	public static double SHOOTER_GATE_SERVO_RIGHT_POSITION_BLOCK = 0.475;
	public static double SHOOTER_GATE_SERVO_RIGHT_POSITION_OUTTAKE = 1;

	public static String SHOOTER_AGITATOR_SERVO_LEFT_NAME = "agitator_servo_left";
	public static String SHOOTER_AGITATOR_SERVO_RIGHT_NAME = "agitator_servo_right";

	public static double SHOOTER_AGITATOR_SERVO_LEFT_POSITION_REST = 0.5;
	public static double SHOOTER_AGITATOR_SERVO_RIGHT_POSITION_REST = 0.5;

	public static double SHOOTER_AGITATOR_SERVO_LEFT_POSITION_PUSH = 0.4;
	public static double SHOOTER_AGITATOR_SERVO_RIGHT_POSITION_PUSH = 0.6;

	public static long SHOOTER_AGITATOR_CYCLE_LENGTH = 250;

	/* VISION -------------------------------------------------------- */

	public static String VISION_WEBCAM1_NAME = "Webcam 1";


	/* GAMEPADS -------------------------------------------------------- */

	public static double GAMEPAD1_RIGHT_STICK_X_CURVE = 4;
	public static double GAMEPAD1_RIGHT_STICK_X_MAX = 1;


	/* EFFECTS -------------------------------------------------------- */

	public static String EFFECTS_LEDS_NAME = "effects_leds"; // Control Hub, Servo 5


	/* NAVIGATION -------------------------------------------------------- */

	public static double NAVIGATION_TOLERANCE = 1.0;

	public static String NAVIGATION_PINPOINT_NAME = "pinpoint";
	public static double NAVIGATION_PINPOINT_OFFSET_X = 84.0;
	public static double NAVIGATION_PINPOINT_OFFSET_Y = 300;
	public static DistanceUnit NAVIGATION_PINPOINT_OFFSET_DISTANCEUNIT = DistanceUnit.MM;
	public static GoBildaPinpointDriver.EncoderDirection NAVIGATION_PINPOINT_ENCODERDIRECTION_X = GoBildaPinpointDriver.EncoderDirection.FORWARD;
	public static GoBildaPinpointDriver.EncoderDirection NAVIGATION_PINPOINT_ENCODERDIRECTION_Y = GoBildaPinpointDriver.EncoderDirection.REVERSED;
	public static GoBildaPinpointDriver.GoBildaOdometryPods NAVIGATION_POD_TYPE = GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD;

	public static double NAVIGATION_ANGULAR_SCALE = 0.997;
	public static double NAVIGATION_LINEAR_SCALE = 0.978;

	public static double NAVIGATION_TOLERANCE_R = 1.0;
	public static double NAVIGATION_TOLERANCE_Y = 7.0; // in degrees
	public static double NAVIGATION_TOLERANCE_X = 1.0;

	public static double NAVIGATION_X_KP = 0.2;
	public static double NAVIGATION_X_KI = 0.4;
	public static double NAVIGATION_X_KD = 0.03;

	public static double NAVIGATION_Y_KP = 0.5;
	public static double NAVIGATION_Y_KI = 4.5;
	public static double NAVIGATION_Y_KD = 0.12;

	public static double NAVIGATION_R_KP = 0.2;
	public static double NAVIGATION_R_KI = 1.0;
	public static double NAVIGATION_R_KD = 0.003;

	public static double NAVIGATION_X_MAXPOWER = 0.6;
	public static double NAVIGATION_Y_MAXPOWER = 0.3;
	public static double NAVIGATION_R_MAXPOWER = 0.3;

	public static long NAVIGATION_SETTLING_TIME = 400; //was 500

	/* PRESETS -------------------------------------------------------- */

	/* ALL AUTONOMOUS -------------------------------------------------------- */

	public static double DRIVETRAIN_POWER_MAX_AUTONOMOUS = 0.6;
	public static long SHOOTER_SHOOT_TIME_AUTONOMOUS = 3000;
	public static long VISION_WAIT_FOR_READY_TIME_AUTONOMOUS = 3000;
	public static long VISION_WAIT_FOR_HIVE_TIP_TIME_AUTONOMOUS = 15000;
	public static long SHOOTER_WAIT_FOR_TIP_TO_FINISH_TIME_AUTONOMOUS = 3000;

	public static DefenderBotPosition RED_UP_START = DefenderBotPosition.where(70, -16, 0);
	public static DefenderBotPosition RED_UP_PARK = DefenderBotPosition.where(-18, -54, 0);

	public static DefenderBotPosition BLUE_UP_START = DefenderBotPosition.where(-68, 13, -180);
	public static DefenderBotPosition BLUE_UP_PARK = DefenderBotPosition.where(15, 59, -180);

	public static DefenderBotPosition RED_GARDEN = DefenderBotPosition.where(63.5, -69, 90);
	public static DefenderBotPosition BLUE_GARDEN = DefenderBotPosition.where(-63.5, 69, -90);

	public static DefenderBotPosition RED_DOWN_HIVE = DefenderBotPosition.where(-69, -11, 0);
	public static DefenderBotPosition BLUE_DOWN_HIVE = DefenderBotPosition.where(69, 11, 180);
	public static DefenderBotSuperPosition UP_START = DefenderBotSuperPosition
		   .whereRedPositionIs(RED_UP_START)
		   .andBluePositionIs(BLUE_UP_START)
		   .andFallbackPositionIs(new DefenderBotPosition(0, 0, 0));

	public static DefenderBotSuperPosition UP_PARK = DefenderBotSuperPosition
		   .whereRedPositionIs(RED_UP_PARK)
		   .andBluePositionIs(BLUE_UP_PARK)
		   .andFallbackPositionIs(new DefenderBotPosition(0, 0, 0));


	/* METHODS -------------------------------------------------------- */

	public BuzzBotConfiguration() {
		super();
	}

}