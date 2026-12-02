package frc.robot.subsystems.extension;

import frc.robot.Constants;
import frc.robot.lib.bases.MotorSubsystem;
import frc.robot.lib.io.MotorIO;
import frc.robot.lib.io.MotorIOPhoenix6;
import frc.robot.lib.io.MotorIOSim;

public class Extension extends MotorSubsystem{
    public static final Extension mInstance = new Extension();

    private Extension() {
        super(
        switch (Constants.currentMode) {
          case REAL -> new MotorIOPhoenix6(ExtensionConstants.extension_CONFIG);
          case SIM -> new MotorIOSim(ExtensionConstants.extension_SIM_CONFIG);
          case REPLAY -> new MotorIO() {};
        },
        "extension",
        "Disconnected extension motor.");
    }
    public void in(){
        setV(-0.38);
    }
    
    public void setMeters(double meters){
        setPositionRot(meters * ExtensionConstants.ROTATIONS_PER_METER);
    }

    public double getMeters(){
        return getPositionRot() / ExtensionConstants.ROTATIONS_PER_METER;
    }

    public void setZero(){
        setPositionRot(0);
    }
}
