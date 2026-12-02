package frc.robot.subsystems.canrange;

import edu.wpi.first.wpilibj.Alert;
import edu.wpi.first.wpilibj.Alert.AlertType;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.lib.io.SensorIO;
import frc.robot.lib.io.SensorIOCANRange;
import frc.robot.lib.io.SensorIOCANRange.SensorIOCANRangeConfig;
import frc.robot.lib.io.SensorIOInputsAutoLogged;
import org.littletonrobotics.junction.Logger;

public class CanRangeBackMiddle extends SubsystemBase{
    private final SensorIO io;
    private final SensorIOInputsAutoLogged inputs = new SensorIOInputsAutoLogged();
    private final Alert disconnectedAlert;
    public static final CanRangeBackMiddle mInstance = new CanRangeBackMiddle();
    private CanRangeBackMiddle(){
        io = new SensorIOCANRange(
                new SensorIOCANRangeConfig(CanRangeConstants.BACK_MIDDLE_ID, CanRangeConstants.CAN_BUS)
                        .withMinDistance(0.01)
                        .withMaxDistance(0.035)
                        .withTriggerHysteresis(0.005)
                        .withMinSignalStrength(10000)
                        .withProximityThreshold(0.035, 0.01)
                        .withFov(0.0, 0.0, 15.0, 15.0),
                CanRangeConstants.DEBOUNCE_SECS);
        disconnectedAlert = new Alert("CanrangeBackMiddle disconnected!", AlertType.kError);
    }

    @Override
    public void periodic(){
        io.updateInputs(inputs);
        Logger.processInputs("Canrange/BackMiddle", inputs);
        disconnectedAlert.set(!inputs.connected);
    }

    public boolean hasGamePiece(){
        return inputs.isTriggered;
    }

}
