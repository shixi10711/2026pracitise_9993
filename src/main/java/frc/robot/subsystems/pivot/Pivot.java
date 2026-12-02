package frc.robot.subsystems.pivot;

import frc.robot.Constants;
import frc.robot.lib.io.MotorIO;
import frc.robot.lib.io.MotorIOPhoenix6;
import frc.robot.lib.io.MotorIOSim;
import frc.robot.lib.bases.MotorSubsystem;

public class Pivot extends MotorSubsystem{
    public static final Pivot mInstance= new Pivot();
    private Pivot() {
    super(
        switch (Constants.currentMode) {
          case REAL -> new MotorIOPhoenix6(PivotConstants.PIVOT_CONFIG);
          case SIM -> new MotorIOSim(PivotConstants.PIVOT_SIM_CONFIG);
          case REPLAY -> new MotorIO() {};
        },
        "pivot",
        "Disconnected pivot motor.");
    }

    public void setAngle(double angle){
        setPositionRot(angle/360);
    }

    /** Current Pivot angle in degrees. */
    public double getAngleDegrees(){
        return getPositionRot() * 360.0;
    }
}
