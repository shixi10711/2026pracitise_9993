package frc.robot.subsystems.extension;

import edu.wpi.first.math.system.plant.DCMotor;
import frc.robot.lib.io.MotorIOPhoenix6.ClosedLoopOutput;
import frc.robot.lib.io.MotorIOPhoenix6.GravityMode;
import frc.robot.lib.io.MotorIOPhoenix6.MotorIOPhoenix6Config;
import frc.robot.lib.io.MotorIOPhoenix6.NeutralMode;
import frc.robot.lib.io.MotorIOSim.MotorIOSimConfig;

public final class ExtensionConstants {
  public static final String CAN_BUS = "rio";

  public static final int extension1_ID = 23;
  public static final int extension2_ID = 24;
  public static final int extension3_ID = 25;

  public static final double ROTOR_TO_MECHANISM_RATIO = (32.0 / 16.0) * (40.0 / 26.0) * (50.0 / 20.0) * (62.0 / 76.0);

  public static final double ROTATIONS_PER_METER =
      1.
          / ExtensionConstants.kCascadeCoefficient
          / (Math.PI * ExtensionConstants.kDrumDiameterMeters);

  public static final double kDrumDiameterMeters = 0.032549;
  public static final double kCascadeCoefficient = 2.0;


  public static final MotorIOPhoenix6Config extension_CONFIG =
      new MotorIOPhoenix6Config(extension1_ID, CAN_BUS)
          .withRotorToMechanismRatio(ROTOR_TO_MECHANISM_RATIO)
          .withInverted(true)
          .withNeutralMode(NeutralMode.BRAKE)
          .withGravityMode(GravityMode.ELEVATOR_STATIC)
          .withCurrentLimits(30.0, 60.0)
          .withSlot0(9, 0.0, 2.6, 0.1, 0, 0, 7.8)
          .withMotionMagic(2 * ROTATIONS_PER_METER, 7 * ROTATIONS_PER_METER)
          .withClosedLoopOutput(ClosedLoopOutput.TORQUE_CURRENT_FOC)
          .withPeakTorqueLimit(200, -200)
          .withFollower(extension2_ID, false)
          .withFollower(extension3_ID, false);


  public static final MotorIOSimConfig extension_SIM_CONFIG =
      new MotorIOSimConfig()
          .withGearbox(DCMotor.getKrakenX60Foc(1))
          .withGearing(ROTOR_TO_MECHANISM_RATIO)
          .withMomentOfInertia(0.01)
          .withVelocityGains(16.0, 0.0)
          .withPositionGains(16.0, 0.0);

  private ExtensionConstants() {}
}
