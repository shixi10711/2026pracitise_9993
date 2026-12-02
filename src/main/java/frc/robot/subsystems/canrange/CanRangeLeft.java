package frc.robot.subsystems.canrange;

import edu.wpi.first.wpilibj.Alert;
import edu.wpi.first.wpilibj.Alert.AlertType;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.lib.io.SensorIO;
import frc.robot.lib.io.SensorIOCANRange;
import frc.robot.lib.io.SensorIOCANRange.SensorIOCANRangeConfig;
import frc.robot.lib.io.SensorIOInputsAutoLogged;
import org.littletonrobotics.junction.Logger;

public class CanRangeLeft extends SubsystemBase{
    private final SensorIO io;
    private final SensorIOInputsAutoLogged inputs = new SensorIOInputsAutoLogged();
    private final Alert disconnectedAlert;
    public static final CanRangeLeft mInstance = new CanRangeLeft();
    private CanRangeLeft(){
        io = new SensorIOCANRange(new SensorIOCANRangeConfig(CanRangeConstants.LEFT_ID, CanRangeConstants.CAN_BUS), CanRangeConstants.DEBOUNCE_SECS);
        disconnectedAlert = new Alert("CanrangeLeft disconnected!", AlertType.kError);
    }

    @Override
    public void periodic(){
        io.updateInputs(inputs);
        Logger.processInputs("Canrange/Left", inputs);
        disconnectedAlert.set(!inputs.connected);
    }

    public boolean hasGamePiece(){
        return inputs.isTriggered;
    }

}
