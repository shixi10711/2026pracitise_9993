package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.intake.IntakeLeft;
import frc.robot.subsystems.intake.IntakeRight;
import frc.robot.subsystems.pivot.Pivot;
import frc.robot.subsystems.pivot.PivotConstants;

public class PutCoral extends Command{
    public PutCoral(){
        addRequirements(IntakeLeft.mInstance,IntakeRight.mInstance);
    }

    @Override
    public void execute(){
        if(Pivot.mInstance.getAngleDegrees() < PivotConstants.MIN_EJECT_ANGLE_DEG){
            IntakeLeft.mInstance.set(7);
            IntakeRight.mInstance.set(7);
        }
        else{
            IntakeLeft.mInstance.set(-7);
            IntakeRight.mInstance.set(-7);
        }
    }

    @Override
    public void end(boolean interrupted){
        IntakeLeft.mInstance.stop();
        IntakeRight.mInstance.stop();
    }
}
