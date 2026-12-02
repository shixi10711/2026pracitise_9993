package frc.robot.subsystems.intake;

import edu.wpi.first.math.system.plant.DCMotor;
import frc.robot.lib.io.MotorIOPhoenix6.ClosedLoopOutput;
import frc.robot.lib.io.MotorIOPhoenix6.MotorIOPhoenix6Config;
import frc.robot.lib.io.MotorIOPhoenix6.NeutralMode;
import frc.robot.lib.io.MotorIOSim.MotorIOSimConfig;
import frc.robot.subsystems.canrange.CanRangeBackMiddle;
import frc.robot.subsystems.canrange.CanRangeFrontMiddle;

public final class IntakeConstants {
  public static final String CAN_BUS = "rio";

  public static final int intakeLeft_ID = 53;
  public static final int intakeRight_ID = 52;
  public static final int intakeHorizontal_ID = 54;

  public static final double ROTOR_TO_MECHANISM_RATIO = 50.0 / 9.0 * 38.0 / 12.0 * 38.0 / 12.0;

  public static final MotorIOPhoenix6Config intakeLeft_CONFIG =
      new MotorIOPhoenix6Config(intakeLeft_ID, CAN_BUS)
          .withRotorToMechanismRatio(ROTOR_TO_MECHANISM_RATIO)
          .withInverted(false)
          .withNeutralMode(NeutralMode.BRAKE)
          .withCurrentLimits(30.0, 60.0)
          .withSlot0(10, 0.0, 0, 0, 0, 0.0, 0.)
          .withClosedLoopOutput(ClosedLoopOutput.TORQUE_CURRENT_FOC)
          .withPeakTorqueLimit(200, -200);

    public static final MotorIOPhoenix6Config intakeRight_CONFIG =
      new MotorIOPhoenix6Config(intakeRight_ID, CAN_BUS)
          .withRotorToMechanismRatio(ROTOR_TO_MECHANISM_RATIO)
          .withInverted(true)
          .withNeutralMode(NeutralMode.BRAKE)
          .withCurrentLimits(30.0, 60.0)
          .withSlot0(10, 0.0, 0, 0, 0, 0.0, 0)
          .withClosedLoopOutput(ClosedLoopOutput.TORQUE_CURRENT_FOC)
          .withPeakTorqueLimit(200, -200);

    public static final MotorIOPhoenix6Config intakeHorizontal_CONFIG =
      new MotorIOPhoenix6Config(intakeHorizontal_ID, CAN_BUS)
          .withRotorToMechanismRatio(ROTOR_TO_MECHANISM_RATIO)
          .withInverted(true)
          .withNeutralMode(NeutralMode.BRAKE)
          .withCurrentLimits(30.0, 60.0)
          .withSlot0(10, 0.0, 0, 0, 0, 0.0, 0.)
          .withClosedLoopOutput(ClosedLoopOutput.TORQUE_CURRENT_FOC)
          .withPeakTorqueLimit(200, -200);

  public static final MotorIOSimConfig IntakeHorizontal_SIM_CONFIG =
      new MotorIOSimConfig()
          .withGearbox(DCMotor.getKrakenX60Foc(1))
          .withGearing(ROTOR_TO_MECHANISM_RATIO)
          .withMomentOfInertia(0.01)
          .withVelocityGains(16.0, 0.0)
          .withPositionGains(16.0, 0.0);

  
  public static final CanRangeFrontMiddle canrange = CanRangeFrontMiddle.mInstance;
  public static final CanRangeBackMiddle backMiddle = CanRangeBackMiddle.mInstance;

  private IntakeConstants() {}
}
