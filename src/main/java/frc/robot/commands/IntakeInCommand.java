package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.canrange.CanRangeBackMiddle;
import frc.robot.subsystems.extension.Extension;
import frc.robot.subsystems.intake.IntakeHorizontal;
import frc.robot.subsystems.intake.IntakeLeft;
import frc.robot.subsystems.intake.IntakeRight;
import frc.robot.subsystems.pivot.Pivot;
import frc.robot.subsystems.wrist.Wrist;

public class IntakeInCommand extends Command{
    public IntakeInCommand(){
        addRequirements(Extension.mInstance,Pivot.mInstance,IntakeHorizontal.mInstance,IntakeLeft.mInstance,IntakeRight.mInstance,Wrist.mInstance);
    }

    @Override
    public void execute(){
        if(!CanRangeBackMiddle.mInstance.hasGamePiece()){
            Extension.mInstance.in();
            Pivot.mInstance.setAngle(3);
            Wrist.mInstance.setAngle(0.34 * 360);
            IntakeHorizontal.mInstance.in();
            IntakeLeft.mInstance.set(7);
            IntakeRight.mInstance.set(7);
        }
        else{
            IntakeHorizontal.mInstance.stop();
            IntakeLeft.mInstance.stop();
            IntakeRight.mInstance.stop();
            Pivot.mInstance.setAngle(45);
            Wrist.mInstance.setAngle(30);
        }
    }

    @Override
    public void end(boolean interrupted){
        Pivot.mInstance.setAngle(60);
        Wrist.mInstance.setAngle(30);
        IntakeHorizontal.mInstance.stop();
        IntakeLeft.mInstance.stop();
        IntakeRight.mInstance.stop();
    }
    
}
