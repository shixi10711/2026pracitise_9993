package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.extension.Extension;
import frc.robot.subsystems.pivot.Pivot;
import frc.robot.subsystems.wrist.Wrist;

public class L4 extends Command{
    public L4(){
        addRequirements(Extension.mInstance,Pivot.mInstance,Wrist.mInstance);
    }

    @Override
    public void execute(){
        Extension.mInstance.setMeters(0.95);
        Pivot.mInstance.setAngle(75);
        Wrist.mInstance.setAngle(90);
    }

    @Override
    public void end(boolean interrupted){
        Extension.mInstance.setMeters(0.05);
        Pivot.mInstance.setAngle(60);
        Wrist.mInstance.setAngle(30);
        
    }
}
