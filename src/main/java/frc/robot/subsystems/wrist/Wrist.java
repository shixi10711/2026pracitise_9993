package frc.robot.subsystems.wrist;

import frc.robot.Constants;
import frc.robot.lib.bases.MotorSubsystem;
import frc.robot.lib.io.MotorIO;
import frc.robot.lib.io.MotorIOPhoenix6;
import frc.robot.lib.io.MotorIOSim;

public class Wrist extends MotorSubsystem {
  public static final Wrist mInstance = new Wrist();

  private Wrist() {
    super(
        switch (Constants.currentMode) {
          case REAL -> new MotorIOPhoenix6(WristConstants.WRIST_CONFIG);
          case SIM -> new MotorIOSim(WristConstants.WRIST_SIM_CONFIG);
          case REPLAY -> new MotorIO() {};
        },
        "wrist",
        "Disconnected wrist motor.");
  }

  /** Rotate the Wrist to an absolute angle (degrees). */
  public void setAngle(double degrees) {
    setPositionRot(degrees / 360.0);
  }

  /** Current Wrist angle in degrees. */
  public double getAngle() {
    return getPositionRot() * 360.0;
  }
}
