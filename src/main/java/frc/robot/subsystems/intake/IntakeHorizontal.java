package frc.robot.subsystems.intake;

import frc.robot.Constants;
import frc.robot.lib.bases.MotorSubsystem;
import frc.robot.lib.io.MotorIO;
import frc.robot.lib.io.MotorIOPhoenix6;
import frc.robot.lib.io.MotorIOSim;
import frc.robot.subsystems.wrist.WristConstants;

public class IntakeHorizontal extends MotorSubsystem {
  public static final IntakeHorizontal mInstance = new IntakeHorizontal();

  private IntakeHorizontal() {
    super(
        switch (Constants.currentMode) {
          case REAL -> new MotorIOPhoenix6(IntakeConstants.intakeHorizontal_CONFIG);
          case SIM -> new MotorIOSim(WristConstants.WRIST_SIM_CONFIG);
          case REPLAY -> new MotorIO() {};
        },
        "intakeHorizontal",
        "Disconnected intake horizontal motor.");
  }


  /** Run the horizontal intake inward. */
  public void in() {
    setV(8);
  }

  public void out(){
    setV(-8);
  }

}
