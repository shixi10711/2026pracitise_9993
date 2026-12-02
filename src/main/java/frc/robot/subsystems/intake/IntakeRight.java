package frc.robot.subsystems.intake;

import frc.robot.Constants;
import frc.robot.lib.bases.MotorSubsystem;
import frc.robot.lib.io.MotorIO;
import frc.robot.lib.io.MotorIOPhoenix6;
import frc.robot.lib.io.MotorIOSim;
import frc.robot.subsystems.wrist.WristConstants;

public class IntakeRight extends MotorSubsystem{
    public static final IntakeRight mInstance = new IntakeRight();
    private IntakeRight() {
    super(
        switch (Constants.currentMode) {
          case REAL -> new MotorIOPhoenix6(IntakeConstants.intakeRight_CONFIG);
          case SIM -> new MotorIOSim(WristConstants.WRIST_SIM_CONFIG);
          case REPLAY -> new MotorIO() {};
        },
        "intakeRight",
        "Disconnected intake right motor.");
  }

    public void set(double volts){
        setV(volts);
    }
    
}
