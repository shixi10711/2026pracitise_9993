package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.extension.Extension;
import frc.robot.subsystems.pivot.Pivot;
import frc.robot.subsystems.wrist.Wrist;

public class L3 extends Command{
    public L3(){
        addRequirements(Extension.mInstance,Pivot.mInstance,Wrist.mInstance);
    }

    @Override
    public void execute(){
        Extension.mInstance.setMeters(0.55);
        Pivot.mInstance.setAngle(60);
        Wrist.mInstance.setAngle(60);
    }

    @Override
    public void end(boolean interrupted){
        Extension.mInstance.setMeters(0);
        Pivot.mInstance.setAngle(60);
        Wrist.mInstance.setAngle(30);
        
    }
}
