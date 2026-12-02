package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.pivot.Pivot;
import frc.robot.subsystems.wrist.Wrist;

public class L2Back extends Command{
    public L2Back(){
        addRequirements(Pivot.mInstance,Wrist.mInstance);
    }

    @Override
    public void execute(){
        Pivot.mInstance.setAngle(135.);
        Wrist.mInstance.setAngle(90.);
    }

    @Override
    public void end(boolean interrupted){
        Pivot.mInstance.setAngle(60);
        Wrist.mInstance.setAngle(30);
    }
}
