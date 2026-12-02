package frc.robot.subsystems.wrist;

import edu.wpi.first.math.system.plant.DCMotor;
import frc.robot.lib.io.MotorIOPhoenix6.ClosedLoopOutput;
import frc.robot.lib.io.MotorIOPhoenix6.GravityMode;
import frc.robot.lib.io.MotorIOPhoenix6.MotorIOPhoenix6Config;
import frc.robot.lib.io.MotorIOPhoenix6.NeutralMode;
import frc.robot.lib.io.MotorIOSim.MotorIOSimConfig;

public final class WristConstants {
  public static final String CAN_BUS = "rio";

  public static final int WRIST_ID = 51;

  public static final double ROTOR_TO_MECHANISM_RATIO = 50.0 / 9.0 * 38.0 / 12.0 * 38.0 / 12.0;

  public static final MotorIOPhoenix6Config WRIST_CONFIG =
      new MotorIOPhoenix6Config(WRIST_ID, CAN_BUS)
          .withRotorToMechanismRatio(ROTOR_TO_MECHANISM_RATIO)
          .withInverted(true)
          .withNeutralMode(NeutralMode.BRAKE)
          .withCurrentLimits(30.0, 60.0)
          .withSlot0(250, 0.0, 40, 0, 0, 0.0, 0.)
          .withClosedLoopOutput(ClosedLoopOutput.TORQUE_CURRENT_FOC)
          .withPeakTorqueLimit(200, -200)
          .withGravityMode(GravityMode.ARM_COSINE)
          .withMotionMagic(1.3, 2.6,0)
          ;

  public static final MotorIOSimConfig WRIST_SIM_CONFIG =
      new MotorIOSimConfig()
          .withGearbox(DCMotor.getKrakenX60Foc(1))
          .withGearing(ROTOR_TO_MECHANISM_RATIO)
          .withMomentOfInertia(0.01)
          .withVelocityGains(16.0, 0.0)
          .withPositionGains(16.0, 0.0);

  private WristConstants() {}
}
