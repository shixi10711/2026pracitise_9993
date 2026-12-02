package frc.robot.subsystems.canrange;

import edu.wpi.first.wpilibj.Alert;
import edu.wpi.first.wpilibj.Alert.AlertType;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.lib.io.SensorIO;
import frc.robot.lib.io.SensorIOCANRange;
import frc.robot.lib.io.SensorIOCANRange.SensorIOCANRangeConfig;
import frc.robot.lib.io.SensorIOInputsAutoLogged;
import org.littletonrobotics.junction.Logger;

public class CanRangeRight extends SubsystemBase{
    private final SensorIO io;
    private final SensorIOInputsAutoLogged inputs = new SensorIOInputsAutoLogged();
    private final Alert disconnectedAlert;
    public static final CanRangeRight mInstance = new CanRangeRight();
    private CanRangeRight(){
        io = new SensorIOCANRange(new SensorIOCANRangeConfig(CanRangeConstants.RIGHT_ID, CanRangeConstants.CAN_BUS), CanRangeConstants.DEBOUNCE_SECS);
        disconnectedAlert = new Alert("CanrangeRight disconnected!", AlertType.kError);
    }


    @Override
    public void periodic(){
        io.updateInputs(inputs);
        Logger.processInputs("Canrange/Right", inputs);
        disconnectedAlert.set(!inputs.connected);
    }

    public boolean hasGamePiece(){
        return inputs.isTriggered;
    }

}
