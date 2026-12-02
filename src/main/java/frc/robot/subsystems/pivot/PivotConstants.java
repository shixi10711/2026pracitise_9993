package frc.robot.subsystems.pivot;

import edu.wpi.first.math.system.plant.DCMotor;
import frc.robot.lib.io.MotorIOPhoenix6.ClosedLoopOutput;
import frc.robot.lib.io.MotorIOPhoenix6.GravityMode;
import frc.robot.lib.io.MotorIOPhoenix6.MotorIOPhoenix6Config;
import frc.robot.lib.io.MotorIOPhoenix6.NeutralMode;
import frc.robot.lib.io.MotorIOSim.MotorIOSimConfig;

public class PivotConstants {
    public static final String CAN_BUS = "rio";

    public static final int Pivot1_ID = 20;
    public static final int Pivot2_ID = 21;
    public static final int Pivot3_ID = 22;
    
    public static final double ROTOR_TO_MECHANISM_RATIO = 120.83;

    /** Below this Pivot angle the coral is kept in (hold); above it the intake ejects. */
    public static final double MIN_EJECT_ANGLE_DEG = 90.0;

    public static final MotorIOPhoenix6Config PIVOT_CONFIG =
      new MotorIOPhoenix6Config(Pivot1_ID, CAN_BUS)
          .withRotorToMechanismRatio(ROTOR_TO_MECHANISM_RATIO)
          .withInverted(true)
          .withNeutralMode(NeutralMode.BRAKE)
          .withCurrentLimits(30.0, 60.0)
          .withSlot0(330, 0, 78, 0.2, 0, 0.0, 11.)
          .withClosedLoopOutput(ClosedLoopOutput.TORQUE_CURRENT_FOC)
          .withPeakTorqueLimit(200, -200)
          .withGravityMode(GravityMode.ARM_COSINE)
          .withMotionMagic(0.25, 1,0)
          .withFollower(Pivot2_ID, false)
          .withFollower(Pivot3_ID, false)
          ;
  public static final MotorIOSimConfig PIVOT_SIM_CONFIG =
      new MotorIOSimConfig()
          .withGearbox(DCMotor.getKrakenX60Foc(1))
          .withGearing(ROTOR_TO_MECHANISM_RATIO)
          .withMomentOfInertia(0.01)
          .withVelocityGains(16.0, 0.0)
          .withPositionGains(16.0, 0.0);

    private PivotConstants() {}

}
