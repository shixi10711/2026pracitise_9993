package frc.robot;

import edu.wpi.first.wpilibj.RobotBase;

public final class Constants {
  public enum Mode {
    REAL,
    SIM,
    REPLAY
  }

  /** Set to {@link Mode#REPLAY} here if you want to replay a log instead of running a live sim. */
  private static final Mode simMode = Mode.SIM;

  /**
   * Real robots always run {@link Mode#REAL}; anything launched through the simulator
   * automatically gets {@code simMode}.
   */
  public static final Mode currentMode = RobotBase.isReal() ? Mode.REAL : simMode;

  private Constants() {}
}
